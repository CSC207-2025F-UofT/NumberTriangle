import java.io.*;

/**
 * This is the provided NumberTriangle class to be used in this coding task.
 *
 * Note: This is like a tree, but some nodes in the structure have two parents.
 *
 * The structure is shown below. Observe that the parents of e are b and c, whereas
 * d and f each only have one parent. Each row is complete and will never be missing
 * a node. So each row has one more NumberTriangle object than the row above it.
 *
 *                  a
 *                b   c
 *              d   e   f
 *            h   i   j   k
 *
 * Also note that this data structure is minimally defined and is only intended to
 * be constructed using the loadTriangle method, which you will implement
 * in this file. We have not included any code to enforce the structure noted above,
 * and you don't have to write any either.
 *
 *
 * See NumberTriangleTest.java for a few basic test cases.
 *
 * Extra: If you decide to solve the Project Euler problems (see main),
 *        feel free to add extra methods to this class. Just make sure that your
 *        code still compiles and runs so that we can run the tests on your code.
 *
 */
public class NumberTriangle {

    private int root;

    private NumberTriangle left;
    private NumberTriangle right;

    public NumberTriangle(int root) {
        this.root = root;
    }

    public void setLeft(NumberTriangle left) {
        this.left = left;
    }


    public void setRight(NumberTriangle right) {
        this.right = right;
    }

    public int getRoot() {
        return root;
    }


    /**
     * [not for credit]
     * Set the root of this NumberTriangle to be the max path sum
     * of this NumberTriangle, as defined in Project Euler problem 18.
     * After this method is called, this NumberTriangle should be a leaf.
     *
     * Hint: think recursively and use the idea of partial tracing from first year :)
     *
     * Note: a NumberTriangle contains at least one value.
     */
    public void maxSumPath() {
        // for fun [not for credit]:
    }


    public boolean isLeaf() {
        return right == null && left == null;
    }


    /**
     * Follow path through this NumberTriangle structure ('l' = left; 'r' = right) and
     * return the root value at the end of the path. An empty string will return
     * the root of the NumberTriangle.
     *
     * You can decide if you want to use a recursive or an iterative approach in your solution.
     *
     * You can assume that:
     *      the length of path is less than the height of this NumberTriangle structure.
     *      each character in the string is either 'l' or 'r'
     *
     * @param path the path to follow through this NumberTriangle
     * @return the root value at the location indicated by path
     *
     */
    public int retrieve(String path) {
        NumberTriangle current = this;

        for (char direction : path.toCharArray()) {
            if (direction == 'l') {
                current = current.left;
            } else if (direction == 'r') {
                current = current.right;
            }
        }

        return current.getRoot();
    }

    /** Read in the NumberTriangle structure from a file.
     *
     * You may assume that it is a valid format with a height of at least 1,
     * so there is at least one line with a number on it to start the file.
     *
     * See resources/input_tree.txt for an example NumberTriangle format.
     *
     * @param fname the file to load the NumberTriangle structure from
     * @return the topmost NumberTriangle object in the NumberTriangle structure read from the specified file
     * @throws IOException may naturally occur if an issue reading the file occurs
     */
    public static NumberTriangle loadTriangle(String fname) throws IOException {
        InputStream inputStream = null;

        inputStream = NumberTriangle.class.getClassLoader().getResourceAsStream(fname);

        if (inputStream == null) {
            inputStream = NumberTriangle.class.getClassLoader().getResourceAsStream("resources/" + fname);
        }

        if (inputStream == null) {
            try {
                inputStream = new FileInputStream(fname);
            } catch (FileNotFoundException e) {
                // Ignore and try next approach
            }
        }

        if (inputStream == null) {
            try {
                inputStream = new FileInputStream("resources/" + fname);
            } catch (FileNotFoundException e) {
                // Ignore and try next approach
            }
        }

        if (inputStream == null) {
            throw new FileNotFoundException("Could not find file: " + fname +
                    " (tried as resource, resources/" + fname + ", and as file)");
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));

        int lineCount = 0;
        String line = br.readLine();
        while (line != null) {
            lineCount++;
            line = br.readLine();
        }

        br.close();

        inputStream = NumberTriangle.class.getClassLoader().getResourceAsStream(fname);
        if (inputStream == null) {
            inputStream = NumberTriangle.class.getClassLoader().getResourceAsStream("resources/" + fname);
        }
        if (inputStream == null) {
            try {
                inputStream = new FileInputStream(fname);
            } catch (FileNotFoundException e) {
                try {
                    inputStream = new FileInputStream("resources/" + fname);
                } catch (FileNotFoundException e2) {
                    throw new FileNotFoundException("File not found after reset: " + fname);
                }
            }
        }

        br = new BufferedReader(new InputStreamReader(inputStream));

        NumberTriangle[][] triangle = new NumberTriangle[lineCount][];

        for (int i = 0; i < lineCount; i++) {
            line = br.readLine();
            if (line == null) {
                throw new IOException("Unexpected end of file at line " + i);
            }
            String[] numbers = line.trim().split("\\s+");
            triangle[i] = new NumberTriangle[numbers.length];

            for (int j = 0; j < numbers.length; j++) {
                int num = Integer.parseInt(numbers[j]);
                triangle[i][j] = new NumberTriangle(num);
            }
        }
        br.close();

        for (int i = 0; i < lineCount - 1; i++) {
            for (int j = 0; j < triangle[i].length; j++) {
                triangle[i][j].setLeft(triangle[i + 1][j]);
                triangle[i][j].setRight(triangle[i + 1][j + 1]);
            }
        }

        return triangle[0][0];
    }

    public static void main(String[] args) throws IOException {
        NumberTriangle mt = null;
        try {
            mt = NumberTriangle.loadTriangle("input_tree.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Failed to load input_tree.txt: " + e.getMessage());
            return;
        }

        if (mt == null) {
            System.out.println("Triangle is null after loading");
            return;
        }

        System.out.println("Root value: " + mt.getRoot());
        System.out.println("Left child: " + mt.retrieve("l"));
        System.out.println("Right child: " + mt.retrieve("r"));
        System.out.println("Left-left grandchild: " + mt.retrieve("ll"));

        mt.maxSumPath();
        System.out.println(mt.getRoot());
    }
}

