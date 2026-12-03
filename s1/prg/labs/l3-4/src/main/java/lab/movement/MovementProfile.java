package lab.movement;

public record MovementProfile(
  Double walkingSpeed,
  Double runningSpeed,
  Double swimmingSpeed
) {
  public MovementProfile {
    if (walkingSpeed != null && walkingSpeed <= 0) {
      throw new IllegalArgumentException("Walking speed must be positive");
    }

    if (runningSpeed != null && runningSpeed <= 0) {
      throw new IllegalArgumentException("Running speed must be positive");
    }

    if (swimmingSpeed != null && swimmingSpeed <= 0) {
      throw new IllegalArgumentException("Swimming speed must be positive");
    }
  }

  public Double getSpeed(MovementType type) {
    return switch(type) {
      case WALK -> walkingSpeed;
      case RUN -> runningSpeed;
      case SWIM -> swimmingSpeed;
    };
  }
}
