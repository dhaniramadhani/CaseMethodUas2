package UasPrakt24;

public class BinarySearchTreefilm24 {
    NodeFilm24 root;

    public BinarySearchTreefilm24(){
        root = null;
    }
    public boolean isEmpty(){
        return root == null;
    }
    public void add(Film24 data){
       NodeFilm24 newNode = new NodeFilm24(data);
       if(isEmpty()){
           root = newNode;
       } else {
           NodeFilm24 current = root;
           while(true){

            if(data.kodeFilm.compareTo(current.data.kodeFilm) < 0){

                if(current.left == null){
                    current.left = newNode;
                    return;
                } 
                    current = current.left;
                
            } else {
                if(current.right == null){
                    current.right = newNode;
                    return;
                }
                    current = current.right;
                }
            }
        }
    }
    public boolean find(String kodeFilm){
        NodeFilm24 current = root;

        while(current != null){
            int compare = kodeFilm.compareTo(current.data.kodeFilm);

            if(compare == 0){

                return true;

            } else if(compare < 0){
                current = current.left;

            } else {
                current = current.right;
            }
        }
        return false;
    }

    public void traverseInOrder(NodeFilm24 node){
        if(node != null){
            traverseInOrder(node.left);
            node.data.tampilInformasi();
            System.out.println("========================");
            traverseInOrder(node.right);
        }
    }

    public void traversePreOrder(NodeFilm24 node){
        if(node != null){
            node.data.tampilInformasi();
            System.out.println("========================");
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }

    public int hitungJumlahFilm(NodeFilm24 node){
        if(node == null){
            return 0;
        } else {
            return 1 + hitungJumlahFilm(node.left) + hitungJumlahFilm(node.right);
        }
    }

    public Film24 cariRatingTertinggi(NodeFilm24 node){

        if(node == null){
            return null;
        }
        Film24 tertinggi = node.data;
        Film24 kiri = cariRatingTertinggi(node.left);
        Film24 kanan = cariRatingTertinggi(node.right);

        if(kiri != null && kiri.rating > tertinggi.rating){
            tertinggi = kiri;
        }
        if(kanan != null && kanan.rating > tertinggi.rating){
            tertinggi = kanan;
        }
        return tertinggi;
    }      
}