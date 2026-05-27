def print_subseuences(arr, ind, length, curr):
    
    if ind>=length:
        print(curr) #prints after each decision is made - "To print or not to print?"
        return 1
    curr.append(arr[ind])
    left_total = print_subseuences(arr,ind+1,length,curr)
    curr.pop()
    right_total = print_subseuences(arr,ind+1,length,curr)
    return left_total + right_total

def main():
    arr = [1,2,3,4,5]
    length = len(arr)
    total=0
    total = print_subseuences(arr, 0, length, [])
    print(total)
if __name__ == "__main__":
    main()