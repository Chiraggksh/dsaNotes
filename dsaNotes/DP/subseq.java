package dsaNotes.DP;

/*
0-1 knapsack 
mjhe pta h iski problem statement lene vahi items h such that the profit is maximum and i can just take it or leave it 
lets see why not greedy works?

chal ek eg: weight=[3,2,5]
            value=[30,40,60] MAX WT= 6
ab agar greedy tarike se jayega to dimaag khega value ke basis p sort krle and 60 lele but usse tu sirf vahi 60 value rkhh paega but agar tune dimaag lgaya hota
local maxima ke chakkar me greedy na hua hota and all possible combinations follow krta tb pta chlta ki bcc i can use 30,40 both and fir meri value 70 hojayegii hence we need to check all possible combinations


 */