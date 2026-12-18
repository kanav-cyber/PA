class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) {
            return head;
        }
        ArrayList<ListNode> list = new ArrayList<>();
        ListNode temp = head;
        while (temp != null) {
            list.add(temp);
            temp = temp.next;
        }
        int n = list.size();
        int check = n - n % k;
        int a = 0;
        while (a < check) {
            int left = a;
            int right = a + k - 1;
            while (left < right) {
                ListNode b = list.get(left);
                list.set(left, list.get(right));
                list.set(right, b);
                left++;
                right--;
            }
            a += k;
        }
        for (int i = 0; i < n - 1; i++) {
            list.get(i).next = list.get(i + 1);
        }
        list.get(n - 1).next = null;

        return list.get(0);
    }
}