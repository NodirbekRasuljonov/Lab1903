//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    Random randoms=new Random();
    int minRandom=1;
    int maxRandom=100;
    int smallest= Integer.MAX_VALUE;
    int largest=Integer.MIN_VALUE;
    for (int i=0;i<10;i++){
        int current=randoms.nextInt(maxRandom)+minRandom;
        System.out.println(current);
        if(current<smallest){
            smallest=current;
        }
        if (current>largest){
            largest=current;
        }
    }

    System.out.println("\n");
    System.out.println(smallest);
    System.out.println(largest);




}

