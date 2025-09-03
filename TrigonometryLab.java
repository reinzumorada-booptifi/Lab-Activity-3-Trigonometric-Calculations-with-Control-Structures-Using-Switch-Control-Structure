package trigonometrylab;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;
import static java.lang.Math.*;

/**
 *
 * @author Student
 */
public class TrigonometryLab {

    static Scanner input = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Trigonometry Lab ===");
            System.out.println("Choose a problem to run:");
            System.out.println("1: Trigonometric Function Calculator");
            System.out.println("2: Angle Quadrant Detector");
            System.out.println("3: Right Triangle Solver");
            System.out.println("4: Trigonometric Identity Verifier");
            System.out.println("5: Wave Properties Analyzer");
            System.out.println("0: Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> problem1(scanner);
                case 2 -> problem2(scanner);
                case 3 -> problem3(scanner);
                case 4 -> problem4(scanner);
                case 5 -> problem5(scanner);
                case 0 -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ============================
    // Problem 1: Trigonometric Function Calculator
    // ============================
    public static void problem1(Scanner scanner) {
        System.out.print("Enter an angle in degrees: ");
        double degrees = input.nextDouble();

        System.out.println("Choose a function:");
        System.out.println("1: Sine");
        System.out.println("2: Cosine");
        System.out.println("3: Tangent");
        System.out.println("4: All three");
        System.out.print("Enter your choice (1-4): ");
        int choice = input.nextInt();

        double radians = Math.toRadians(degrees);

        switch (choice) {
            case 1 -> System.out.println("Sine of " + degrees + " degrees: " + Math.sin(radians));
            case 2 -> System.out.println("Cosine of " + degrees + " degrees: " + Math.cos(radians));
            case 3 -> {
                if ((Math.abs(degrees % 180 - 90) < 1) || (Math.abs(degrees % 180 + 90) < 1)) {
                    System.out.println("Warning: Tangent is undefined for angles close to 90° or 270°.");
                }   System.out.println("Tangent of " + degrees + " degrees: " + Math.tan(radians));
            }
            case 4 -> {
                System.out.println("Sine of " + degrees + " degrees: " + Math.sin(radians));
                System.out.println("Cosine of " + degrees + " degrees: " + Math.cos(radians));
                if ((Math.abs(degrees % 180 - 90) < 1) || (Math.abs(degrees % 180 + 90) < 1)) {
                    System.out.println("Warning: Tangent is undefined for angles close to 90° or 270°.");
                }   System.out.println("Tangent of " + degrees + " degrees: " + Math.tan(radians));
            }
            default -> System.out.println("Invalid choice. Please choose a number between 1 and 4.");
        }
        // Critical Thinking Questions:
        // - We convert degrees to ridians because most programming languages trigonometric function expect input in radians, not degrees.
        // - Tangent is undefined at angles where cosine equals zero because it involves division by cosine (tan = sin/cos).
        // - You could calculate reciprocal function by taking the inverse of sine, cosine, and tangent, while checking for zero to prevent division errors.
            }

    public static boolean isUndefinedTangent(double degrees) {
        double angle = degrees % 360;
        return (abs(angle - 90) <= 1 || abs(angle - 270) <= 1);
    }

    // ============================
    // Problem 2: Angle Quadrant Detector
    // ============================
    public static void problem2(Scanner scanner) {
        System.out.print("Enter an angle in degrees: ");
        double degrees = scanner.nextDouble();

        double angle = ((degrees % 360) + 360) % 360;

        String quadrant;
        String sinSign;
        String cosSign;
        String tanSign;

        if (angle == 0 || angle == 360) {
            quadrant = "Positive X-axis";
            sinSign = "Zero";
            cosSign = "Positive";
            tanSign = "Zero";
        } else if (angle == 90) {
            quadrant = "Positive Y-axis";
            sinSign = "Positive";
            cosSign = "Zero";
            tanSign = "Undefined";
        } else if (angle == 180) {
            quadrant = "Negative X-axis";
            sinSign = "Zero";
            cosSign = "Negative";
            tanSign = "Zero";
        } else if (angle == 270) {
            quadrant = "Negative Y-axis";
            sinSign = "Negative";
            cosSign = "Zero";
            tanSign = "Undefined";
        } else if (angle > 0 && angle < 90) {
            quadrant = "Quadrant I";
            sinSign = "Positive";
            cosSign = "Positive";
            tanSign = "Positive";
        } else if (angle > 90 && angle < 180) {
            quadrant = "Quadrant II";
            sinSign = "Positive";
            cosSign = "Negative";
            tanSign = "Negative";
        } else if (angle > 180 && angle < 270) {
            quadrant = "Quadrant III";
            sinSign = "Negative";
            cosSign = "Negative";
            tanSign = "Positive";
        } else {
            quadrant = "Quadrant IV";
            sinSign = "Negative";
            cosSign = "Positive";
            tanSign = "Negative";
        }

        System.out.println("Normalized Angle: " + angle + "°");
        System.out.println("Quadrant: " + quadrant);
        System.out.println("Sine: " + sinSign);
        System.out.println("Cosine: " + cosSign);
        System.out.println("Tangent: " + tanSign);
    }
        // Critical Thinking Questions:
        // - Normalizing angles ensures they fall within a standard 0°-360° (or  0-2π) range, making it easier to accurately identify their quadrant. 
        // - The signs of trig function vary by quadrant sine is positive in I and II, cosine in I and VI, and tangent in I and III.
        // - Angles on the axes (like 0°,90°,180°.270°) require special handling because one or more trig functons may be zero or undefied.
    
    // ============================
    // Problem 3: Right Triangle Solver
    // ============================
    public static void problem3(Scanner scanner) {
        System.out.println("Right Triangle Solver");
        System.out.println("Choose known values:");
        System.out.println("1: Two sides");
        System.out.println("2: One side and one angle (<90°)");
        int choice = scanner.nextInt();

        double a = 0, b = 0, c = 0;
        double A = 0, B = 0, C = 90;

        switch (choice) {
            case 1 -> {
                System.out.print("Enter side a: ");
                a = scanner.nextDouble();
                System.out.print("Enter side b: ");
                b = scanner.nextDouble();
                c = sqrt(a * a + b * b);
                A = toDegrees(atan2(a, b));
                B = 90 - A;
            }
            case 2 -> {
                System.out.print("Enter known side: ");
                a = scanner.nextDouble();
                System.out.print("Enter known angle (<90°): ");
                A = scanner.nextDouble();
                if (A >= 90) {
                    System.out.println("Invalid angle!");
                    return;
                }   B = 90 - A;
                c = a / sin(toRadians(A));
                b = c * cos(toRadians(A));
            }
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }

        double area = 0.5 * a * b;
        System.out.printf("Sides: a=%.2f, b=%.2f, c=%.2f%n", a, b, c);
        System.out.printf("Angles: A=%.2f°, B=%.2f°, C=%.2f°%n", A, B, C);
        System.out.printf("Area = %.2f%n", area);
    }

    // Critical Thinking Questions:
        // - In a right triangle, the right angle takes up 90°, so the other two angles must each be less 90° to keep the total at 180°.
        // - The program uses conditional ligic to solve for missing sides or angles based on which values are given, applying appropiate trigonometric or pythagorean formulas.
        // - If the given values dont't satisfy triagle rules (like angle sum ≠ 180° or side lengths invalid), the program should detect and report an error or return no solution. 
    
    // ============================
    // Problem 4: Trigonometric Identity Verifier
    // ============================
    public static void problem4(Scanner scanner) {
        System.out.print("Enter an angle in degrees: ");
        double degrees = scanner.nextDouble();
        double rad = toRadians(degrees);

        double sinVal = sin(rad);
        double cosVal = cos(rad);
        double tanVal = tan(rad);
        double tolerance = 1e-6;

        double lhs1 = sinVal * sinVal + cosVal * cosVal;
        System.out.println("sin²θ + cos²θ = " + lhs1 + " (Should be 1)");

        if (!isUndefinedTangent(degrees)) {
            double lhs2 = 1 + tanVal * tanVal;
            double rhs2 = 1 / (cosVal * cosVal);
            System.out.println("1 + tan²θ = " + lhs2 + ", sec²θ = " + rhs2);
        } else {
            System.out.println("tan undefined, skipping identity 2");
        }

        double lhs3 = sin(toRadians(2 * degrees));
        double rhs3 = 2 * sinVal * cosVal;
        System.out.println("sin(2θ) = " + lhs3 + ", 2sinθcosθ = " + rhs3);
    }
        // Critical Thinking Questions:
        // - We need a tolerance because floating-point numbers can have small rounding errors, making exact comparisons unreliable. 
        // - Identities involving subtraction, like sin²(x) + cos²(x) = 1, are most senitive becasuse tiny errors can accumulate and affect the result.
        // - We could extend this by coding additional identities using functions and verifying them within a set tolerance for a range of angles.
    
    // ============================
    // Problem 5: Wave Properties Analyzer
    // ============================
    public static void problem5(Scanner scanner) {
        System.out.print("Enter amplitude: ");
        double A = scanner.nextDouble();
        System.out.print("Enter frequency (Hz): ");
        double f = scanner.nextDouble();
        System.out.print("Enter phase shift (degrees): ");
        double phase = toRadians(scanner.nextDouble());
        System.out.print("Enter time (seconds): ");
        double t = scanner.nextDouble();

        double omega = 2 * PI * f;
        double value = A * sin(omega * t + phase);
        System.out.printf("Wave value at t=%.2f is %.6f%n", t, value);

        if (abs(value - A) < 1e-6) {
            System.out.println("Wave is at a peak.");
        } else if (abs(value + A) < 1e-6) {
            System.out.println("Wave is at a trough.");
        } else if (abs(value) < 1e-6) {
            System.out.println("Wave is at a zero-crossing.");
        } else {
            System.out.println("Wave is between peak and trough.");
        }

        double nextPeak = (PI / 2 - phase) / omega;
        if (nextPeak < t) {
            nextPeak += 1.0 / f;
        }
        System.out.printf("Next peak occurs at t=%.4f seconds%n", nextPeak);
        
        // Critical Thinking Questions:
        // - A peak or though was idenfified by comparing a point to its neighboring values to find local maxima or minima.
        // - The program searched sequentially through the data, checking for changes in slope to lacate the next local maximum.
        // - To handle non-sinusoidal waves, the algorihm could be adapted to detect general patters or use signal processing techniques like derivative checks or Fourier analysis.
    }
}