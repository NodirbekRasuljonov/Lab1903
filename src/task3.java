void main() {
    //TASK3

    double a;
    double b;
    double c;
    double delta;
    int numberOfR;
    double x1;
    double x2;
    Scanner scn=new Scanner(System.in);
    System.out.print("Please Enter a : ");
    a=scn.nextInt();
    while (a<=0){
        System.out.print("Please enter correct number for a : ");
        a=scn.nextInt();
    }

//    System.out.println();
    System.out.print("Please Enter b : ");
    b=scn.nextInt();
    System.out.print("Please Enter c : ");
    c=scn.nextInt();
    delta=(b*b)-(4*a*c);
    System.out.println("Delta: "+delta);
    if(delta>0){
        numberOfR=1;
    }else if(delta==0){
        numberOfR=0;
    }
    else {
        numberOfR=-1;
    }
    System.out.println("Number of roots: "+numberOfR);
    switch (delta > 0 ? 1 : (delta < 0 ? -1 : 0)){
        case 1:
            x1=(-b-Math.sqrt(delta))/(2*a);
            x2=(-b+Math.sqrt(delta))/(2*a);
            System.out.println("Case 1: X1 = "+x1);
            System.out.println("Case 1: X2 = "+x2);
            break;
        case 0:
            x1=x2=-b/(2*a);
            System.out.println("Case 0:x1=x2: "+x1+x2);
            break;
        case -1:
            x1=-b/(2*a);
            x2=Math.sqrt(-delta)-(2*a);
            System.out.println("Case -1: x1: "+x1);
            System.out.println("Case -1: x2: "+x2);



    }



}