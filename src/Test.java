public class Test {
    static void main(String[] args) {
        String s1= "I was very satisfied with the service.";
        String s2="The e-Bike is quite comfortable to ride.";
        String s3="The battery life of the e-Bike is impressive.";
        String s4="The customer support was helpful and responsive.";
        String s5="I would recommend this e-Bike to my friends and family.";
        Feedback f=new Feedback("Emma","Waston","2844735283@qq.com");
        f.analyseFeedback(false,s1,s2,s3,s4,s5);

        System.out.println(f);
    }
}
