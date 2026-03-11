package com.abstraction_topics;


//Class implementing both interfaces (multiple inheritance via interfaces)
public class Payments implements Gpay, Phonepay {

@Override
public void upi() {
   System.out.println("UPI in Phonepay");
}

@Override
public void transfer() {
   // Since both interfaces have transfer(), we provide ONE implementation
   // (this is allowed; it satisfies both contracts)
   System.out.println("Transfer in Gpay");
}

@Override
public void scanner() {
   System.out.println("Scanner in Gpay");
}

public static void main(String[] args) {
   Payments pt = new Payments();

   pt.upi();       // UPI in Phonepay
   pt.transfer();  // Transfer in Gpay
   pt.scanner();   // Scanner in Gpay
}
}