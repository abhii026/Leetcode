class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int total=numBottles;
        int empty=numBottles;
        while(empty>=numExchange){
            int newBottles=(int)Math.floor(empty/numExchange);
            total+=newBottles;
            empty=empty%numExchange+newBottles;
        }
        return total;
    }
}

// class Solution(object):
//     def numWaterBottles(self, numBottles, numExchange):

//         total = numBottles
//         empty = numBottles

//         while empty >= numExchange:
//             newBottles = empty // numExchange
//             total += newBottles
//             empty = empty % numExchange + newBottles

//         return total