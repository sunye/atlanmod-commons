package org.atlanmod.commons.modeling.core.mutable;

public class MutableBoolean implements Comparable<MutableBoolean>, Mutable<Boolean> {

  private boolean value;

  /**
   * Sets the value of the stored boolean
   *
   * @param newValue the new value to store
   */
  public void fromPrimitive(boolean newValue) {
    this.value = newValue;
  }

  /** Sets the value of the stored boolean to false */
  public void setFalse() {
    this.value = false;
  }

  /** Sets the value of the stored boolean to true */
  public void setTrue() {
    this.value = true;
  }

    /**
     * Toggles the value of the store boolean
     */
  public void toggle() {
      this.value = !value;
  }

  /**
   * Gets the value of the stored boolean
   *
   * @return the stored boolean
   */
  public boolean toPrimitive() {
    return this.value;
  }

  /**
   * Checks whether the current value of the stored boolean is {@code true}.
   *
   * @return {@code true} if the stored boolean is {@code true}, {@code false} otherwise.
   */
  public boolean isTrue() {
    return this.value;
  }

  /**
   * Checks whether the current value of the stored boolean is {@code false}.
   *
   * @return {@code true} if the stored boolean is {@code false}, {@code false} otherwise.
   */
  public boolean isFalse() {
    return !this.value;
  }

  @Override
  public Boolean get() {
    return this.value;
  }

  @Override
  public void set(final Boolean newValue) {
    this.value = newValue.booleanValue();
  }

  @Override
  public int compareTo(final MutableBoolean other) {
    return Boolean.compare(this.value, other.value);
  }
}
