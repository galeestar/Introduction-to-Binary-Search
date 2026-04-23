class BinarySearch {
    
    public static int binarySearch(int[] arr,int target)
    {
        int low=0;
        int high=arr.length - 1;
        while (low <= high)
        {
            int mid=(low+high)/2;
            if (arr[mid]==target)
            {
                return mid;
            
                
            }
            else if (arr[mid]<target)
            {
                low=mid - 1; //search right
            
            }
             else if (arr[mid]>target)
             {
                high=mid - 1; //search left 
             }
            return -1;    
            
            }
            
        }
        
       public static void main(String[] args) {
           int[] arr={10,13,22,27,33,35,47,65,71,96,112};
           int target=22;
           int result=binarySearch(arr, target);
           if (result != 1)
           {
               System.out.println("Element found at Index"+result);
           
               
           }
           else
           {
               System.out.println("Element not found at Index");
           }
       } 
       }
