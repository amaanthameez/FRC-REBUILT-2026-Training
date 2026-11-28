// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

/**
 * This class defines the runtime mode used by AdvantageKit. The mode is always "real" when running
 * on a roboRIO. Change the value of "simMode" to switch between "sim" (physics sim) and "replay"
 * (log replay from a file).
 */
public final class Constants {
  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

  public static enum Mode {
    /** Running on a real robot. */
    REAL,

    /** Running a physics simulator. */
    SIM,

    /** Replaying from a log file. */
    REPLAY
  }

  public static class IntakeConstants{
    public final static int leftMotorPort = 31;
    public final static int rightMotorPort = 32;
    public final static int pivotMotorPort = 17;

  }

  public static class ShooterConstants {
    public final static int bottomMotorPort = 0;
    public final static int leftMotorPort = 1;
    public final static int rightMotorPort = 2;
    public final static double kS = 0.3;
    public final static double kV = 0.12;
    public final static double kA = 0;
    public final static double kG = 0;
    public final static double kP = 0.37;
    public final static double kI = 0;
    public final static double kD = 0;
  }
}
