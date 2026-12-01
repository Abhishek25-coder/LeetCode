
class Solution {
    public List<Integer> getRow(int rowIndex) {

        List<List<Integer>> result = new ArrayList<>();

        // First row
        List<Integer> first = new ArrayList<>();
        first.add(1);
        result.add(first);

        // Generate remaining rows
        for(int row = 1; row <= rowIndex; row++) {

            List<Integer> currRow = new ArrayList<>();

            // Starting element
            currRow.add(1);

            List<Integer> prevRow = result.get(row - 1);

            // Middle elements
            for(int i = 1; i < row; i++) {
                currRow.add(prevRow.get(i) + prevRow.get(i - 1));
            }

            // Ending element
            currRow.add(1);

            result.add(currRow);
        }

        return result.get(rowIndex);
    }
}
