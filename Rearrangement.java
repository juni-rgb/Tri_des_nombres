class Main {
    public static void main(String[] args) {
int[]nb={0,10,3,2,6,7,9,1,4,8,5};
for(int i = 0; i < nb.length; i++){
for (int j=i+1; j< nb.length; j++){     if (nb[i] > nb[j]) {
            int temp = nb[i];
            nb[i] = nb[j];  
            nb[j] = temp;  
        }
    }
}
System.out.print("Tableau trié: ");
for (int i = 0; i< nb.length; i++){
    System.out.print(nb[i] + " ");
        }
    }
}
