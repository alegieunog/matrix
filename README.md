# matrix

The purpose of this class is to write an algorithm that takes an array arr of length n with integer values.
Given an integer k, where k < n, create two new arrays.

One should have the minimum possible values of the array arr with a length of n minus k where the highest k values have been removed.
The other should have the maximum possible values of the array arr with a length of n minus k where the lowest k values have been removed.

Return an array with each of the sum of the values in both new arrays - {min,max}.

Example: arr = {1,2,3,4,5}; n = 5; k = 2 will return {6,12} - 6 is the sum of {1,2,3} and 12 is the sum of {3,4,5}.
DO NOT USE ANY SORT LIBRARY FUNCTIONS.

My additional conditions:
* If the task is not possible then the code should return {0,0}.
