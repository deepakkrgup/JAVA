// Online Java Compiler
// Use this editor to write, compile and run your Java code online
class MyArrayList<T>{
    T arr [] ;
    int size ; 
    int capacity ; 
    
    MyArrayList(){
        this.size = 0 ;
        this.capacity = 1 ;
        this.arr = new T[this.capacity] ;
    }
    
    void resize(){
        System.out.println("increasing size of the array") ;
        this.capacity = this.capacity*2 ;
        T temp[] = new T[capacity]
        for(int i =0 ;i<this.size ;i++){
            temp[i] = this.arr[i] ;
        }
        
        this.arr= temp ;
    }
    
    void add(T x){
      if (this.size == this.capacity){
          this.resize() ;
      }
      this.arr[this.size] =x ;
      this.size++ ;
    }
    
    T get(int x){
        return this.arr[x] ;
    }
    
    // insert 
    
    void insert(T x , int pos) ; 
    
    void delete(int index) ;
    
    
    
    
}


class ArrayLst
 {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
    }
}