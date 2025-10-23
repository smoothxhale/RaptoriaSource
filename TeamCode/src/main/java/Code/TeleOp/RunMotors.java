package Code.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "RunMotors")
public class RunMotors extends OpMode {

    // --- Drivetrain Motors ---
    DcMotor Left;
    DcMotor Right;

    @Override
    public void init() {
        // --- HARDWARE MAPPING ---
        Right = hardwareMap.dcMotor.get("Right");
        Left = hardwareMap.dcMotor.get("Left");

        // --- MOTOR CONFIGURATION ---
        Right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addLine("--- RunMotors Initialized ---");
        telemetry.addLine("This program will run all motors st full power.");
        telemetry.update();
    }

    @Override
    public void loop() {

        // --- 1. POWER THE MOTORS ---
        Left.setPower(1);
        Right.setPower(-1);

        // --- 2. TELEMETRY ---
        telemetry.addLine("--- Motor Diagnostic ---");
        telemetry.addLine();
        telemetry.addData("Right Power", "%.2f", Right.getPower());
        telemetry.addData("Left Power", "%.2f", Left.getPower());
        telemetry.update();
    }
}