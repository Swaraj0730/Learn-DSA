package TcsCodeVita;

import java.util.*;

public class Main {

    enum Dir {
        NORTH(-1, 0),
        EAST(0, 1),
        SOUTH(1, 0),
        WEST(0, -1);

        final int dr, dc;

        Dir(int dr, int dc) {
            this.dr = dr;
            this.dc = dc;
        }

        Dir turnLeft() {
            switch (this) {
                case NORTH: return WEST;
                case WEST:  return SOUTH;
                case SOUTH: return EAST;
                case EAST:  return NORTH;
                default:    return this;
            }
        }

        Dir turnRight() {
            switch (this) {
                case NORTH: return EAST;
                case EAST:  return SOUTH;
                case SOUTH: return WEST;
                case WEST:  return NORTH;
                default:    return this;
            }
        }

        static Dir fromString(String s) {
            switch (s.toLowerCase(Locale.ROOT)) {
                case "north": return NORTH;
                case "south": return SOUTH;
                case "east":  return EAST;
                case "west":  return WEST;
                default: throw new IllegalArgumentException("Unknown direction: " + s);
            }
        }

        boolean isOpposite(Dir other) {
            return (this == NORTH && other == SOUTH)
                    || (this == SOUTH && other == NORTH)
                    || (this == EAST  && other == WEST)
                    || (this == WEST  && other == EAST);
        }
    }

    static class CheckpointState {
        final int r, c;
        final Dir dir;
        final int strength;

        CheckpointState(int r, int c, Dir dir, int strength) {
            this.r = r;
            this.c = c;
            this.dir = dir;
            this.strength = strength;
        }
    }

    static class Robot {
        final String name;
        final char team;
        final String moves;
        int r, c;
        Dir dir;
        int strength = 0;
        boolean alive = true;
        boolean permanentlyEliminated = false;
        boolean revivingThisMove = false;
        CheckpointState savedCheckpoint = null;

        Robot(String name, String moves) {
            this.name = name;
            this.team = name.charAt(0);
            this.moves = moves;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            System.out.println(0);
            return;
        }

        int R = sc.nextInt();
        int C = sc.nextInt();

        boolean[][] obstacle = new boolean[R][C];
        String[][] checkpointAt = new String[R][C];
        Set<String> collectedCheckpoints = new HashSet<>();

        Map<String, int[]> initialPos = new HashMap<>();
        Map<String, Robot> robotMap = new LinkedHashMap<>();
        List<String> robotOrder = new ArrayList<>();

        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                String cell = sc.next();
                if ("#".equals(cell)) {
                    obstacle[r][c] = true;
                } else if (cell.startsWith("c") && cell.length() > 1 && Character.isDigit(cell.charAt(1))) {
                    checkpointAt[r][c] = cell;
                } else if (!".".equals(cell)) {
                    initialPos.put(cell, new int[]{r, c});
                }
            }
        }

        int numRobots = initialPos.size();
        for (int i = 0; i < numRobots; i++) {
            String name = sc.next();
            robotOrder.add(name);
        }

        int maxMoves = 0;
        List<String> moveSeqs = new ArrayList<>();
        for (int i = 0; i < numRobots; i++) {
            String seq = sc.next();
            moveSeqs.add(seq);
            maxMoves = Math.max(maxMoves, seq.length());
        }

        for (int i = 0; i < numRobots; i++) {
            String name = sc.next();
            String dirStr = sc.next();
            String seq = moveSeqs.get(robotOrder.indexOf(name));
            Robot bot = new Robot(name, seq);
            int[] pos = initialPos.get(name);
            bot.r = pos[0];
            bot.c = pos[1];
            bot.dir = Dir.fromString(dirStr);
            robotMap.put(name, bot);
        }

        List<Robot> robots = new ArrayList<>(robotMap.values());

        for (int step = 0; step < maxMoves; step++) {
            // Collect cells currently occupied by robots reviving from previous step
            Set<Long> revivingCells = new HashSet<>();
            for (Robot bot : robots) {
                if (bot.alive && !bot.permanentlyEliminated && bot.revivingThisMove) {
                    revivingCells.add(encode(bot.r, bot.c, C));
                }
            }

            // 1. All active robots move simultaneously
            for (Robot bot : robots) {
                if (!bot.alive || bot.permanentlyEliminated) continue;
                if (step >= bot.moves.length()) continue;

                char cmd = bot.moves.charAt(step);
                Dir targetDir = bot.dir;
                if (cmd == 'L') {
                    targetDir = bot.dir.turnLeft();
                } else if (cmd == 'R') {
                    targetDir = bot.dir.turnRight();
                }
                bot.dir = targetDir;

                int nr = bot.r + bot.dir.dr;
                int nc = bot.c + bot.dir.dc;
                if (canEnter(nr, nc, R, C, obstacle, revivingCells)) {
                    bot.r = nr;
                    bot.c = nc;
                }
            }

            // Clear revival-blocking flag from prior move
            for (Robot bot : robots) {
                bot.revivingThisMove = false;
            }

            // 2. Checkpoints collected before any fight
            Set<String> newlyCollected = new HashSet<>();
            for (Robot bot : robots) {
                if (!bot.alive || bot.permanentlyEliminated) continue;
                String cp = checkpointAt[bot.r][bot.c];
                if (cp != null && !collectedCheckpoints.contains(cp)) {
                    bot.strength += 10;
                    bot.savedCheckpoint = new CheckpointState(bot.r, bot.c, bot.dir, bot.strength);
                    newlyCollected.add(cp);
                }
            }
            collectedCheckpoints.addAll(newlyCollected);

            // 3. Lasers fire and fights resolved on post-checkpoint snapshot
            Map<Robot, Integer> snapshotStrength = new IdentityHashMap<>();
            for (Robot bot : robots) {
                snapshotStrength.put(bot, bot.strength);
            }

            Set<Robot> destroyedInMove = new HashSet<>();
            Map<Robot, Integer> killGain = new IdentityHashMap<>();
            for (Robot bot : robots) {
                killGain.put(bot, 0);
            }

            // Precompute current positions of active robots
            Map<Long, List<Robot>> cellOccupants = new HashMap<>();
            for (Robot bot : robots) {
                if (bot.alive && !bot.permanentlyEliminated) {
                    cellOccupants.computeIfAbsent(encode(bot.r, bot.c, C), k -> new ArrayList<>()).add(bot);
                }
            }

            // Same-cell fights (opposing teams sharing a cell)
            for (List<Robot> group : cellOccupants.values()) {
                if (group.size() >= 2) {
                    Robot a = group.get(0);
                    Robot b = group.get(1);
                    if (a.team != b.team) {
                        resolvePairFight(a, b, snapshotStrength, destroyedInMove, killGain);
                    }
                }
            }

            // Laser attacks (each active robot not already destroyed fires along its facing direction)
            for (Robot shooter : robots) {
                if (!shooter.alive || shooter.permanentlyEliminated || destroyedInMove.contains(shooter)) {
                    continue;
                }
                Robot target = findFirstRobotInBeam(shooter, R, C, obstacle, cellOccupants, destroyedInMove);
                if (target != null && target.team != shooter.team) {
                    boolean targetFacesShooter = target.dir.isOpposite(shooter.dir);
                    if (targetFacesShooter) {
                        resolvePairFight(shooter, target, snapshotStrength, destroyedInMove, killGain);
                    } else {
                        // One-way attack: target is destroyed regardless of strength; shooter gains 5
                        destroyedInMove.add(target);
                        if (killGain.get(shooter) == 0) {
                            killGain.put(shooter, 5);
                        }
                    }
                }
            }

            // Apply kill strength gains (max +5 per robot per move) to surviving robots
            for (Robot bot : robots) {
                if (bot.alive && !bot.permanentlyEliminated && !destroyedInMove.contains(bot)) {
                    bot.strength += Math.min(5, killGain.get(bot));
                }
            }

            // 4. Destroyed robots revived at latest checkpoint or permanently eliminated
            for (Robot bot : robots) {
                if (destroyedInMove.contains(bot)) {
                    if (bot.savedCheckpoint != null) {
                        bot.r = bot.savedCheckpoint.r;
                        bot.c = bot.savedCheckpoint.c;
                        bot.dir = bot.savedCheckpoint.dir;
                        bot.strength = bot.savedCheckpoint.strength;
                        bot.alive = true;
                        bot.revivingThisMove = true;
                    } else {
                        bot.alive = false;
                        bot.permanentlyEliminated = true;
                    }
                }
            }
        }

        List<Robot> survivors = new ArrayList<>();
        for (Robot bot : robots) {
            if (bot.alive && !bot.permanentlyEliminated) {
                survivors.add(bot);
            }
        }

        if (survivors.isEmpty()) {
            System.out.println(0);
        } else {
            survivors.sort(Comparator.comparing(r -> r.name));
            for (Robot bot : survivors) {
                System.out.println(bot.name + " " + bot.strength);
            }
        }
    }

    private static void resolvePairFight(
            Robot a,
            Robot b,
            Map<Robot, Integer> snapshotStrength,
            Set<Robot> destroyedInMove,
            Map<Robot, Integer> killGain) {
        int sa = snapshotStrength.get(a);
        int sb = snapshotStrength.get(b);
        if (sa > sb) {
            destroyedInMove.add(b);
            if (killGain.get(a) == 0) {
                killGain.put(a, 5);
            }
        } else if (sb > sa) {
            destroyedInMove.add(a);
            if (killGain.get(b) == 0) {
                killGain.put(b, 5);
            }
        } else {
            destroyedInMove.add(a);
            destroyedInMove.add(b);
        }
    }

    private static Robot findFirstRobotInBeam(
            Robot shooter,
            int R,
            int C,
            boolean[][] obstacle,
            Map<Long, List<Robot>> cellOccupants,
            Set<Robot> destroyedInMove) {
        int cr = shooter.r + shooter.dir.dr;
        int cc = shooter.c + shooter.dir.dc;
        while (cr >= 0 && cr < R && cc >= 0 && cc < C) {
            if (obstacle[cr][cc]) {
                return null;
            }
            List<Robot> botsHere = cellOccupants.get(encode(cr, cc, C));
            if (botsHere != null) {
                for (Robot candidate : botsHere) {
                    if (candidate != shooter && !destroyedInMove.contains(candidate)) {
                        return candidate;
                    }
                }
            }
            cr += shooter.dir.dr;
            cc += shooter.dir.dc;
        }
        return null;
    }

    private static boolean canEnter(
            int r,
            int c,
            int R,
            int C,
            boolean[][] obstacle,
            Set<Long> revivingCells) {
        if (r < 0 || r >= R || c < 0 || c >= C) return false;
        if (obstacle[r][c]) return false;
        return !revivingCells.contains(encode(r, c, C));
    }

    private static long encode(int r, int c, int C) {
        return ((long) r) * C + c;
    }
}
