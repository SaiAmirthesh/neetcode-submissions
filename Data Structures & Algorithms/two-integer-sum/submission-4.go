func twoSum(nums []int, target int) []int {
    hash:=make(map[int]int);
	for i:=0;i<len(nums);i++{
		hash[nums[i]] = i;
	}
	for i:=0;i<len(nums);i++{
		need:=target-nums[i];

		index,exists:=hash[need];
		if exists && index!=i {
			return []int{i,index};
		}
	}
	return []int{-1,-1};
}
