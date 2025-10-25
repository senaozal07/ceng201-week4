//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
int n=1024;
int count =0;
    while(n>1){
        n=n/2;
        count++;
        System.out.print(n+" ");
    }
    System.out.println("Total divisions:"+count);
}
