
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r = i;
                    int c = j;

                    while (c < n && land[i][c] == 1) {
                        c++;
                    }

                    while (r < m && land[r][j] == 1) {
                        r++;
                    }

                    int bottomRow = r - 1;
                    int rightCol = c - 1;

                    result.add(new int[]{
                        i, j, bottomRow, rightCol
                    });

                    for (int x = i; x <= bottomRow; x++) {
                        for (int y = j; y <= rightCol; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
