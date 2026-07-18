
public class ThrowAndThrowsEx {
static void checkEligibility(int age) throws Exception {
if (age < 18) {
         throw new Exception("Not eligible for voting");
     } 
else {
         System.out.println("Eligible for voting!");
}
}
public static void main(String[] args) {
try {
checkEligibility(45); // method call
} catch (Exception e) {
System.out.println("Exception handled:" + e.getMessage());
}
}
}
