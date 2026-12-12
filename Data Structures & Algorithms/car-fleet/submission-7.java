class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Map<Integer, Double> carValues = new HashMap<>();
        ArrayList<Double> sortedCarValues = new ArrayList<>();

        for (int i = 0; i < position.length; i++) {

            // if position + target * speed is greater than then it catches up
            double carValue = (double) (target - position[i]) / speed[i];
            carValues.put(position[i], carValue);
        }

        int[] sortedPositions = position.clone();

        Arrays.sort(sortedPositions);

        for (int i = 0; i < sortedPositions.length / 2; i++) {
            int temp = sortedPositions[i];
            sortedPositions[i] = sortedPositions[sortedPositions.length - i - 1];
            sortedPositions[sortedPositions.length - i - 1] = temp;
        }

        for (int carPosition : sortedPositions) {
            if (carValues.containsKey(carPosition)) {
                sortedCarValues.add(carValues.get(carPosition));
            }
        }
        
        Stack<Double> fleetStack = new Stack<>();

        for (double t : sortedCarValues) {
            if (fleetStack.isEmpty() || t > fleetStack.peek()) {
                fleetStack.push(t);
            }
        }

        return fleetStack.size();
    }
}

