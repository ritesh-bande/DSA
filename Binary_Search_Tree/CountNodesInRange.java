/* Binary Tree Node Structure
class Node {
    int data;
    Node left, right;
    public Node(int d)
    {
        data = d;
        left = right = null;
    }
}
*/

class Solution {
    int getCount(Node root, int low, int high) {
        // code here
        if (root == null) return 0;
        int count=0;
        if(root.data>=low && root.data<=high){
            count++;
        }


              if (root.data < low) {
                  return getCount(root.right, low, high);
              }

              if (root.data > high) {
                  return getCount(root.left, low, high);
              }

              return count + getCount(root.left, low, high) +  getCount(root.right, low, high);
    }
}
