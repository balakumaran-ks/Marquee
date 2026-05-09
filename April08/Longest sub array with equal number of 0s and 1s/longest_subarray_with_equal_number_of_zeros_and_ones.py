#input
arr = [0,1,1,1,1,1,0,0,0]

arr_size = len(arr)

#support system -> array to store indeices
support = [(2*len(arr)) for x in range(2*len(arr))]

#final result -> longest subarray length
res = 0

#variables to store number of zeros and number of ones
no_z = 0
no_o = 0

for idx in range(len(arr)):
    if arr[idx]==1:
        no_o+=1
    else:
        no_z+=1

    #difference
    diff = no_z - no_o;

    if diff < 0:
        diff
