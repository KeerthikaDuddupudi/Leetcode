class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
      TreeSet<Integer> set1 = new TreeSet<>();
        TreeSet<Integer> set2 = new TreeSet<>();

        for(int x : nums1) {
            set1.add(x);
        }

        for(int x : nums2) {
            set2.add(x);
        }

        TreeSet<Integer> only1 = new TreeSet<>(set1);
        only1.removeAll(set2);

        TreeSet<Integer> only2 = new TreeSet<>(set2);
        only2.removeAll(set1);

        List<List<Integer>> answer = new ArrayList<>();

        answer.add(new ArrayList<>(only1));
        answer.add(new ArrayList<>(only2));

        return answer;
        
    }
}