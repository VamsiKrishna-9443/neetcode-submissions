class Solution {
        public int removeDuplicates(int[] nums) {

                HashSet<Integer> set = new HashSet<>();

                        for(int num : nums) {
                                    set.add(num);
                                            }

                                                    int i = 0;

                                                            for(int num : set) {
                                                                        nums[i] = num;
                                                                                    i++;
                                                                                            }

                                                                                                    return i;
                                                                                                        }
                                                                                                        }
