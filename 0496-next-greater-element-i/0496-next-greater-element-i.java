class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[nums1.length];
        for(int i = nums2.length - 1; i >= 0; i--){
            if(!st.isEmpty()){
                if(st.peek() > nums2[i]){
                    hm.put(nums2[i], st.peek());
                    st.push(nums2[i]);
                }
                else{
                    while(!st.isEmpty() && st.peek() < nums2[i]){
                        st.pop();
                    }
                    if(st.isEmpty()){
                        hm.put(nums2[i], -1);
                        st.push(nums2[i]);
                    }
                    else{
                        hm.put(nums2[i], st.peek());
                        st.push(nums2[i]);
                    }
                }
            }
            else if(i == nums2.length - 1){
                hm.put(nums2[i], -1);
                st.push(nums2[i]);
            }
        }
        int j = 0;
        for(int num : nums1){
            ans[j] = hm.get(num);
            j++;
        }
        return ans;
    }
}