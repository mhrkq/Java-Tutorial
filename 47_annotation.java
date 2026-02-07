// #71 ANNOTATION

// show your intention to the compiler, and the compiler will help you

class annotation 
{
    public static void main(String[] args) 
    {
        BN obj = new BN();
        obj.showTheDataWhichBelongsToThisClass();
    }
}

// @Deprecated // mean that you can use it, but don't use it, as it will be removed from Java soon
class AN
{
    public void showTheDataWhichBelongsToThisClass()
    {
        System.out.println("in A show");
    }
}

class BN extends AN
{
    @Override // if for eg, missing an s for Belong, compiler will point it out, the method name will have wavy red underline
    public void showTheDataWhichBelongsToThisClass()
    {
        System.out.println("in B show");
    }
}