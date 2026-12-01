/* Copyright (c) 2023 FIRST. All rights reserved.
*
* Redistribution and use in source and binary forms, with or without modification,
* are permitted (subject to the limitations in the disclaimer below) provided that
* the following conditions are met:
*
* Redistributions of source code must retain the above copyright notice, this list
* of conditions and the following disclaimer.
*
* Redistributions in binary form must reproduce the above copyright notice, this
* list of conditions and the following disclaimer in the documentation and/or
* other materials provided with the distribution.
*
* Neither the name of FIRST nor the names of its contributors may be used to endorse or
* promote products derived from this software without specific prior written permission.
*
* NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
* LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
* "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
* THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
* ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
* FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
* DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
* SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
* CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
* OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
* OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
*/


package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


import org.firstinspires.ftc.robotcore.external.hardware.camera.CameraCompatibilityManager;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;
import java.util.List;
import com.qualcomm.robotcore.hardware.DcMotor;




@TeleOp(name = "autoAprilTag")
public class ConceptAprilTagIshan extends LinearOpMode {
   private DcMotor frontLeft;
   private DcMotor frontRight;
   private DcMotor backLeft;
   private DcMotor backRight;
   private AprilTagProcessor aprilTag;
   private static final boolean USE_WEBCAM = true;
   private VisionPortal visionPortal;
   double xoffset;




   @Override
   public void runOpMode() {


       CameraCompatibilityManager.getInstance().addQuirk(
               0x046D, 0x0825,
               CameraCompatibilityManager.Quirk.AVOID_LIB_USB_RESET_DEVICE
       );


       initAprilTag();


       // Initialize drive motors
       frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
       frontRight = hardwareMap.get(DcMotor.class, "frontRight");
       backLeft = hardwareMap.get(DcMotor.class, "backLeft");
       backRight = hardwareMap.get(DcMotor.class, "backRight");


       waitForStart();


       while (opModeIsActive()) {


           // Get AprilTag detections
           List<AprilTagDetection> currentDetections =
                   aprilTag.getDetections();


           telemetry.addData(
                   "# AprilTags Detected",
                   currentDetections.size()
           );


           // Read AprilTag positions
           for (AprilTagDetection detection : currentDetections) {


               if (detection.ftcPose != null) {
                   xoffset = detection.ftcPose.x;
               }
           }


           // Stop motors if no AprilTags are detected
           if (currentDetections.isEmpty()) {
               moveRobot(0, 0, 0);
           }


           // Camera controls
           if (gamepad1.dpad_down) {
               visionPortal.stopStreaming();
           } else if (gamepad1.dpad_up) {
               visionPortal.resumeStreaming();
           }


           // Display AprilTag information
           telemetryAprilTag(currentDetections);


           // Update Driver Station
           telemetry.update();
       }


       // Close camera
       visionPortal.close();
   }
   void initAprilTag() {


       // Create the AprilTag processor.
       aprilTag = new AprilTagProcessor.Builder().build();




       VisionPortal.Builder builder = new VisionPortal.Builder();


       builder.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
       builder.enableLiveView(true);
       builder.setStreamFormat(VisionPortal.StreamFormat.MJPEG);
       builder.addProcessor(aprilTag);


       visionPortal = builder.build();
   }






   /**
    * Add telemetry about AprilTag detections.
    */
   void telemetryAprilTag(List<AprilTagDetection> currentDetections) {


       telemetry.addData("# AprilTags Detected", currentDetections.size());


       // Step through the list of detections and display info for each one.
       for (AprilTagDetection detection : currentDetections) {
           if (detection instanceof AprilTagSingleDetection) {
               AprilTagSingleDetection singleDet = (AprilTagSingleDetection) detection;


               if (singleDet.metadata != null) {
                   telemetry.addLine(String.format("\n==== (ID %d) %s", singleDet.id, singleDet.metadata.name));
                   telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
                   telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
                   telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
               } else {
                   telemetry.addLine(String.format("\n==== (ID %d) Unknown", singleDet.id));
                   telemetry.addLine(String.format("Center %6.0f %6.0f   (pixels)", singleDet.center.x, singleDet.center.y));
               }
           } else {
               AprilTagClusterDetection clusterDet = (AprilTagClusterDetection) detection;
               telemetry.addLine(String.format("\n==== Tag Cluster (%s)", clusterDet.metadata.name));
               telemetry.addLine(String.format("Percent tags found: %d", clusterDet.percentClusterFound));
               telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
               telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
               telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
           }
       }   // end for() loop


       // Add "key" information to telemetry
       telemetry.addLine("\nkey:\nXYZ = X (Right), Y (Forward), Z (Up) dist.");
       telemetry.addLine("PRY = Pitch, Roll & Yaw (XYZ Rotation)");
       telemetry.addLine("RBE = Range, Bearing & Elevation");


   }   // end method telemetryAprilTag()
   void moveRobot(double x, double y, double turn) {


       double frontLeftPower = y + x + turn;
       double frontRightPower = y - x - turn;
       double backLeftPower = y - x + turn;
       double backRightPower = y + x - turn;


       double max = Math.max(1.0, Math.max(
               Math.abs(frontLeftPower),
               Math.max(Math.abs(frontRightPower),
                       Math.max(Math.abs(backLeftPower),
                               Math.abs(backRightPower)))));


       frontLeft.setPower(frontLeftPower / max);
       frontRight.setPower(frontRightPower / max);
       backLeft.setPower(backLeftPower / max);
       backRight.setPower(backRightPower / max);
   }
}
