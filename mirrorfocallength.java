import java.util.Scanner;

public class MirrorFocalLength {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("WAKISHA MOCK - CONCAVE MIRROR VERIFICATION");
        
        // Input object distance (user enters positive, we make it negative)
        System.out.print("Enter object distance u (cm): ");
        double u = -scanner.nextDouble(); // Convert to negative for concave mirror
        
        // Input image distance
        System.out.print("Enter image distance v (cm): ");
        double v = scanner.nextDouble();
        
        // Calculate focal length using mirror formula: 1/f = 1/v + 1/u
        double focalLength = 1 / ((1/v) + (1/u));
        
        // Display result
        System.out.printf("\nFocal length f = %.2f cm%n", focalLength);
        
        // Check acceptance criteria
        if (focalLength >= 21.0 && focalLength <= 25.0) {
            System.out.println("RESULT: ACCEPTED - Mirror meets standards!");
        } else {
            System.out.println("RESULT: REJECTED - Mirror does not meet standards!");
        }
        
        scanner.close();
    }
}