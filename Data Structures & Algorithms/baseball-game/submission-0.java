class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int total = 0;

        for (int i = 0; i < operations.length; i++) {
            String str = operations[i];

            if (str.equals("+")) {
                int num1 = st.pop();
                int num2 = st.peek();

                st.push(num1);
                st.push(num1 + num2);

            } else if (str.equals("C")) {
                st.pop();

            } else if (str.equals("D")) {
                st.push(2 * st.peek());

            } else {
                st.push(Integer.parseInt(str));
            }
        }

        for (int num : st) {
            total += num;
        }

        return total;
    }
}