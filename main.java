// import java.util.*;
//  public class main {
//  //sort an array
//      public static void main(String[] args) {
//         Scanner  sc=new Scanner (System.in);
//          System.out.print("enetr number of elemnets:");
//             int n=sc.nextInt();

//                 int arr[]=new int[n];
//          System.out.println("enter the element");
//               for(int i=0; i<n; i++){
//             arr[i]=sc.nextInt();
//          }
//              Arrays.sort(arr);

//           System.out.println("sorted elements");
//               for(int x:arr){
//            System.out.println(x+" ");
//    }
//      }
//  }


// //sum of element in array either positive or negative value
// using hashmap
//  public static void main(String[] args) {
//         Scanner  sc=new Scanner (System.in);
//          System.out.print("enetr number of elemnets:");
//             int n=sc.nextInt();

//                 int arr[]=new int[n];
//          System.out.println("enter the element");
//               for(int i=0; i<n; i++){
//             arr[i]=sc.nextInt();
//  }
//  System.out.println("ente target sum:");
// int target=sc.nextInt();
// // using hashmap
// Map<Integer,Integer>map=new HashMap<>();
// int prefixSum=0;
// boolean found=false;
//   for(int i=0; i<n; i++){
//     prefixSum+=arr[i];

//   // if prefixsum itself==target
//     if(prefixSum==target){
//       System.out.println("subsarray found from o to"+i);
//       found=true;
//       break;
//     }
//   }

//     // chechk if(prefixsum-target)exists in mapping
//     if (map.containsKey(prefixSum - target)) {
//                 System.out.println("Subarray found from index " + (map.get(prefixSum - target) + 1) + " to " + i);
//                 found = true;
//                 break;
//             }

//             // Store prefix sum with index
//             map.put(prefixSum, i);
//         }

//         if (!found) {
//             System.out.println("No subarray with given sum found.");
//         }
//     }
// }
    