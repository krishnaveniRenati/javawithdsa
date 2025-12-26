public class smallest {
    public static void main(String[] args){
    int[] arr={1,2,3,4,5};
    int largest=Integer.MIN_VALUE;
    int second=Integer.MIN_VALUE;
    for(int i=1;i<arr.length; i++){

        if(arr[i]>largest){
            second=largest;
            largest= arr[i];
        
        }
      else if(arr[i]<second);{
            second=arr[i];

           }
        }
        System.out.println("smallest"+second);
    }

    private static void elseif(boolean b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'elseif'");
    }
    }
    

