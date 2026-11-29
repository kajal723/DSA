import java.util.*;
class Codechef
{
    static int dp[];
    public static int earn(int i,Map<Integer,Integer> map,ArrayList<Integer> list){
       if(i >= list.size()) return 0;
        int take = 0;
        if(dp[i] != -1) return dp[i];
        if(i + 1 < list.size() && list.get(i)+1 == list.get(i+1)){
           take = list.get(i) * map.get(list.get(i)) + earn(i+2,map,list);
        }else{
            take =  list.get(i) * map.get(list.get(i)) + earn(i+1,map,list);
        }
   int notTake = earn(i+1,map,list);
   return dp[i]= Math.max(take,notTake);

    }
	public static void main (String[] args) 
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int nums[] = new int[n];
		for(int i = 0;i < n;i++){
		    nums[i] = sc.nextInt();
		}
		 Map<Integer,Integer> map = new HashMap<>();
        for(int ele:nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        
        ArrayList<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        for(int ele:nums){
            if(!list.contains(ele)) list.add(ele);
        }
        dp = new int[list.size()];
        Arrays.fill(dp,-1);
		 int ans =  earn(0,map,list);
		 System.out.println(ans);

	}
}