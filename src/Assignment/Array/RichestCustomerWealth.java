package Assignment.Array;

class RichestCustomerWealth {

    public int maximumWealth(int[][] accounts) {

        // Store the maximum wealth found so far
        int highest = 0;

        // Store the current customer's total wealth
        int currentWealth = 0;

        // Traverse each customer (row)
        for (int i = 0; i < accounts.length; i++) {

            // Traverse each bank account of the current customer
            for (int j = 0; j < accounts[i].length; j++) {

                // Add the current bank balance to customer's wealth
                currentWealth += accounts[i][j];
            }

            // Update highest wealth if current customer is richer
            if (currentWealth > highest) {
                highest = currentWealth;
            }

            // Reset wealth before moving to the next customer
            currentWealth = 0;
        }

        // Return the maximum customer wealth
        return highest;
    }

    // Java program entry point
    public static void main(String[] args) {

        RichestCustomerWealth obj = new RichestCustomerWealth();

        int[][] accounts = {
            {2, 8, 7},
            {7, 1, 3},
            {1, 9, 5}
        };

        int result = obj.maximumWealth(accounts);

        System.out.println("Richest Customer Wealth: " + result);
    }
}

// Pattern: 2D Array Traversal + Running Sum + Maximum Tracking
// Time Complexity: O(m * n) - Visit every element once.
// Space Complexity: O(1) - Uses constant extra space.
//Your biggest takeaway: Whenever a problem asks for the maximum sum of each row in a 2D array, think:
//Traverse row → Calculate sum → Update maximum → Reset sum.
