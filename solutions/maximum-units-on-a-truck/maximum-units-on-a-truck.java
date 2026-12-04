import java.util.Arrays;

class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        // Sort box types by units per box descending
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));

        int totalUnits = 0;
        int remainingBoxes = truckSize;

        for (int[] boxType : boxTypes) {
            if (remainingBoxes == 0) {
                break;
            }
            int availableBoxes = boxType[0];
            int unitsPerBox = boxType[1];

            int boxesToTake = Math.min(availableBoxes, remainingBoxes);
            totalUnits += boxesToTake * unitsPerBox;
            remainingBoxes -= boxesToTake;
        }

        return totalUnits;
    }
}