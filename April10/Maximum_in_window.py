import random

noe = int(input()) #? number of elements
k = int(input()) #? window size

arr = [(random.randrange(1,101))for x in range(noe)]
res = []
dq = []

print(arr)

#! first window
for i in range(k):
    ele = arr[i]
    if len(dq)==0:
        dq.append(ele)
    elif dq[-1]<ele:
        while dq[-1]<ele:
            dq.pop()
            if len(dq)==0:
                break
    dq.append(ele)
res.append(dq[0])

#! sliding the window
le_idx = 0      #? leaving element index

for i in range(k,noe):
    le = arr[le_idx] #? leaving element
    # print(le)
    if dq[0]==le:
        dq.pop(0)
    # print(dq)
    le_idx+=1 #? updateing leaving element index
    ce = arr[i] #? coming element

    if len(dq)==0:
        dq.append(ce)
    elif dq[-1]>=ce:
        dq.append(ce)
    else:
        while dq[-1]<ce:
            dq.pop()
            if len(dq)==0:
                break
        dq.append(ce)
    res.append(dq[0])
print(dq)
print(res)