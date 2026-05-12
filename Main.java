class Parent{
    protected void protect(){
        System.out.println("Hello from protected");
    }
}

class Child extends Parent{
    private void privated(){
        System.out.println("Hello from protected");
    }
}

class Main{
    public static void main(String[] args){
        Child kid = new Child();
        kid.protect();
        System.out.println("Hello world");
    }
}