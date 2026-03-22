package Day_11;

class circularQueue{
    int[] arr;
    int f;
    int r;
    int size;
    public circularQueue(int val) {
        arr=new int[val];
    }

    void add(int val){
        if(size==arr.length){
            System.out.println("Queue is full");
            return;
        }
        arr[r++]=val;
        if(r==arr.length) r=0;
        size++;
    }
    
    int remove(){
        if(size==arr.length){
            System.out.println("Queue is empty");
            return -1000000;
        }
        int ele=arr[f];
        f++;
        if(f==arr.length) f=0;
        size--;
        return ele;
    }
    int peek(){
        return arr[f];
    }

    void display(){
        if(size==0) return;
        if(f>=r){
            for(int i=f;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
        }
        else{
            for(int i=0;i<r;i++){
                System.out.print(arr[i]+" ");
            }
        }
        System.out.println();
    }


}
public class queueCirArrayImp {
    public static void main(String[] args) {
        circularQueue q=new circularQueue(10);
        q.add(10);
        q.add(30);
        q.add(40);
        q.add(56);
        q.add(85);
        q.display();
        int ele=q.remove();
        System.out.println(ele);
        q.display();
        System.out.println(q.remove());
    }
}
