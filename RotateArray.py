def reverse(arr,left,right):
    while left<right:
        arr[left],arr[right]=arr[right],arr[left]
        left+=1
        right-=1
def rotate(arr,n,k):
    k=k%n
    reverse(arr,0,n-1)
    reverse(arr,0,k-1)
    reverse(arr,k,n-1)
n=int(input("Enter a number:"))
print("Enter the elements:")
arr=list(map(int,input().split()))
k=int(input("Enter the value of k:"))
rotate(arr,n,k)
print("Array after rotation:")
print(*arr)