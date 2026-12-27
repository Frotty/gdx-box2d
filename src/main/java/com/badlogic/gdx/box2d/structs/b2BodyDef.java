// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.
package com.badlogic.gdx.box2d.structs;

import com.badlogic.gdx.jnigen.runtime.CHandler;
import com.badlogic.gdx.jnigen.runtime.pointer.Struct;
import com.badlogic.gdx.jnigen.runtime.pointer.StackElementPointer;
import com.badlogic.gdx.jnigen.runtime.pointer.Pointing;
import com.badlogic.gdx.jnigen.runtime.pointer.VoidPointer;
import com.badlogic.gdx.box2d.FFITypes;
import com.badlogic.gdx.box2d.enums.b2BodyType;
import com.badlogic.gdx.box2d.structs.b2Vec2;
import com.badlogic.gdx.box2d.structs.b2Rot;
import com.badlogic.gdx.jnigen.runtime.pointer.integer.BytePointer;
import com.badlogic.gdx.box2d.structs.b2MotionLocks;

/**
 * A body definition holds all the data needed to construct a rigid body. You can safely re-use
 * body definitions. Shapes are added to a body after construction. Body definitions are temporary
 * objects used to bundle creation parameters. Must be initialized using b2DefaultBodyDef().
 * @ingroup body
 */
public final class b2BodyDef extends Struct {

    private final static int __size;

    private final static long __ffi_type;

    static {
        __ffi_type = FFITypes.getCTypeInfo(15).getFfiType();
        __size = CHandler.getSizeFromFFIType(__ffi_type);
    }

    public b2BodyDef(long pointer, boolean freeOnGC) {
        super(pointer, freeOnGC);
    }

    public b2BodyDef(long pointer, boolean freeOnGC, Pointing parent) {
        super(pointer, freeOnGC);
        setParent(parent);
    }

    public b2BodyDef() {
        super(__size);
    }

    public long getSize() {
        return __size;
    }

    public long getFFIType() {
        return __ffi_type;
    }

    public b2BodyDef.b2BodyDefPointer asPointer() {
        return new b2BodyDef.b2BodyDefPointer(getPointer(), false, 1, this);
    }

    public void asPointer(b2BodyDef.b2BodyDefPointer ptr) {
        ptr.setPointer(this);
    }

    /**
     * The body type: static, kinematic, or dynamic.
     */
    public b2BodyType type() {
        return b2BodyType.getByIndex((int) getBufPtr().getUInt(0));
    }

    /**
     * The body type: static, kinematic, or dynamic.
     */
    public void type(b2BodyType type) {
        getBufPtr().setUInt(0, type.getIndex());
    }

    /**
     *  The initial world position of the body. Bodies should be created with the desired position.
     * 	 @note Creating bodies at the origin and then moving them nearly doubles the cost of body
     * 	 creation, especially if the body is moved after shapes have been added.
     */
    public b2Vec2 position() {
        return new b2Vec2(getPointer() + (4), false);
    }

    /**
     *  The initial world position of the body. Bodies should be created with the desired position.
     * 	 @note Creating bodies at the origin and then moving them nearly doubles the cost of body
     * 	 creation, especially if the body is moved after shapes have been added.
     */
    public void position(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (4), 8, this);
    }

    /**
     *  The initial world position of the body. Bodies should be created with the desired position.
     * 	 @note Creating bodies at the origin and then moving them nearly doubles the cost of body
     * 	 creation, especially if the body is moved after shapes have been added.
     */
    public b2Vec2 getPosition() {
        return new b2Vec2(getBufPtr().duplicate(4, 8), true);
    }

    /**
     *  The initial world position of the body. Bodies should be created with the desired position.
     * 	 @note Creating bodies at the origin and then moving them nearly doubles the cost of body
     * 	 creation, especially if the body is moved after shapes have been added.
     */
    public void getPosition(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 4, 8);
    }

    /**
     *  The initial world position of the body. Bodies should be created with the desired position.
     * 	 @note Creating bodies at the origin and then moving them nearly doubles the cost of body
     * 	 creation, especially if the body is moved after shapes have been added.
     */
    public void setPosition(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(4, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The initial world rotation of the body. Use b2MakeRot() if you have an angle.
     */
    public b2Rot rotation() {
        return new b2Rot(getPointer() + (12), false);
    }

    /**
     * The initial world rotation of the body. Use b2MakeRot() if you have an angle.
     */
    public void rotation(b2Rot toSetPtr) {
        toSetPtr.setPointer(getPointer() + (12), 8, this);
    }

    /**
     * The initial world rotation of the body. Use b2MakeRot() if you have an angle.
     */
    public b2Rot getRotation() {
        return new b2Rot(getBufPtr().duplicate(12, 8), true);
    }

    /**
     * The initial world rotation of the body. Use b2MakeRot() if you have an angle.
     */
    public void getRotation(b2Rot toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 12, 8);
    }

    /**
     * The initial world rotation of the body. Use b2MakeRot() if you have an angle.
     */
    public void setRotation(b2Rot toCopyFrom) {
        getBufPtr().copyFrom(12, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The initial linear velocity of the body's origin. Usually in meters per second.
     */
    public b2Vec2 linearVelocity() {
        return new b2Vec2(getPointer() + (20), false);
    }

    /**
     * The initial linear velocity of the body's origin. Usually in meters per second.
     */
    public void linearVelocity(b2Vec2 toSetPtr) {
        toSetPtr.setPointer(getPointer() + (20), 8, this);
    }

    /**
     * The initial linear velocity of the body's origin. Usually in meters per second.
     */
    public b2Vec2 getLinearVelocity() {
        return new b2Vec2(getBufPtr().duplicate(20, 8), true);
    }

    /**
     * The initial linear velocity of the body's origin. Usually in meters per second.
     */
    public void getLinearVelocity(b2Vec2 toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), 20, 8);
    }

    /**
     * The initial linear velocity of the body's origin. Usually in meters per second.
     */
    public void setLinearVelocity(b2Vec2 toCopyFrom) {
        getBufPtr().copyFrom(20, toCopyFrom.getBufPtr(), 0, 8);
    }

    /**
     * The initial angular velocity of the body. Radians per second.
     */
    public float angularVelocity() {
        return getBufPtr().getFloat(28);
    }

    /**
     * The initial angular velocity of the body. Radians per second.
     */
    public void angularVelocity(float angularVelocity) {
        getBufPtr().setFloat(28, angularVelocity);
    }

    /**
     *  Linear damping is used to reduce the linear velocity. The damping parameter can be larger
     * 	 than 1 but the damping effect becomes sensitive to the time step when the damping parameter
     * 	 is large. Generally linear damping is undesirable because it makes objects move slowly as if
     * 	 they are floating.
     */
    public float linearDamping() {
        return getBufPtr().getFloat(32);
    }

    /**
     *  Linear damping is used to reduce the linear velocity. The damping parameter can be larger
     * 	 than 1 but the damping effect becomes sensitive to the time step when the damping parameter
     * 	 is large. Generally linear damping is undesirable because it makes objects move slowly as if
     * 	 they are floating.
     */
    public void linearDamping(float linearDamping) {
        getBufPtr().setFloat(32, linearDamping);
    }

    /**
     *  Angular damping is used to reduce the angular velocity. The damping parameter can be larger
     * 	 than 1.0f but the damping effect becomes sensitive to the time step when the damping
     * 	 parameter is large. Angular damping can be used to slow down rotating bodies.
     */
    public float angularDamping() {
        return getBufPtr().getFloat(36);
    }

    /**
     *  Angular damping is used to reduce the angular velocity. The damping parameter can be larger
     * 	 than 1.0f but the damping effect becomes sensitive to the time step when the damping
     * 	 parameter is large. Angular damping can be used to slow down rotating bodies.
     */
    public void angularDamping(float angularDamping) {
        getBufPtr().setFloat(36, angularDamping);
    }

    /**
     * Scale the gravity applied to this body. Non-dimensional.
     */
    public float gravityScale() {
        return getBufPtr().getFloat(40);
    }

    /**
     * Scale the gravity applied to this body. Non-dimensional.
     */
    public void gravityScale(float gravityScale) {
        getBufPtr().setFloat(40, gravityScale);
    }

    /**
     * Sleep speed threshold, default is 0.05 meters per second
     */
    public float sleepThreshold() {
        return getBufPtr().getFloat(44);
    }

    /**
     * Sleep speed threshold, default is 0.05 meters per second
     */
    public void sleepThreshold(float sleepThreshold) {
        getBufPtr().setFloat(44, sleepThreshold);
    }

    /**
     *  Continuous collision safety factor. The solver only uses continuous collision if there is a
     * 	 risk of tunneling. If the body is moving fast enough to risk tunneling then it is considered
     * 	 a "fast body". This improves performance and prevents movement hitches. If a body moving N
     * 	 meters risks tunneling, then the body will be considered fast if it moves more than a
     * 	 safetyFactor times N meters over one full time step. Non-dimensional. Recommended range
     * 	 [0.01, 0.5]. Default is 0.5 for high performance with low tunneling risk.
     */
    public float safetyFactor() {
        return getBufPtr().getFloat(48);
    }

    /**
     *  Continuous collision safety factor. The solver only uses continuous collision if there is a
     * 	 risk of tunneling. If the body is moving fast enough to risk tunneling then it is considered
     * 	 a "fast body". This improves performance and prevents movement hitches. If a body moving N
     * 	 meters risks tunneling, then the body will be considered fast if it moves more than a
     * 	 safetyFactor times N meters over one full time step. Non-dimensional. Recommended range
     * 	 [0.01, 0.5]. Default is 0.5 for high performance with low tunneling risk.
     */
    public void safetyFactor(float safetyFactor) {
        getBufPtr().setFloat(48, safetyFactor);
    }

    /**
     * Optional body name for debugging. Up to B2_NAME_LENGTH characters
     */
    public BytePointer name() {
        return new BytePointer(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 56 : 52), false);
    }

    /**
     * Optional body name for debugging. Up to B2_NAME_LENGTH characters
     */
    public void name(BytePointer name) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 56 : 52, name.getPointer());
    }

    /**
     * Use this to store application specific body data.
     */
    public VoidPointer userData() {
        return new VoidPointer(getBufPtr().getNativePointer(CHandler.IS_64_BIT ? 64 : 56), false);
    }

    /**
     * Use this to store application specific body data.
     */
    public void userData(VoidPointer userData) {
        getBufPtr().setNativePointer(CHandler.IS_64_BIT ? 64 : 56, userData.getPointer());
    }

    /**
     *  Motion locks to restrict linear and angular movement. Caution: may lead to softer
     * 	 constraints along the locked direction
     */
    public b2MotionLocks motionLocks() {
        return new b2MotionLocks(getPointer() + (CHandler.IS_64_BIT ? 72 : 60), false);
    }

    /**
     *  Motion locks to restrict linear and angular movement. Caution: may lead to softer
     * 	 constraints along the locked direction
     */
    public void motionLocks(b2MotionLocks toSetPtr) {
        toSetPtr.setPointer(getPointer() + (CHandler.IS_64_BIT ? 72 : 60), 3, this);
    }

    /**
     *  Motion locks to restrict linear and angular movement. Caution: may lead to softer
     * 	 constraints along the locked direction
     */
    public b2MotionLocks getMotionLocks() {
        return new b2MotionLocks(getBufPtr().duplicate(CHandler.IS_64_BIT ? 72 : 60, 3), true);
    }

    /**
     *  Motion locks to restrict linear and angular movement. Caution: may lead to softer
     * 	 constraints along the locked direction
     */
    public void getMotionLocks(b2MotionLocks toCopyTo) {
        toCopyTo.getBufPtr().copyFrom(0, getBufPtr(), CHandler.IS_64_BIT ? 72 : 60, 3);
    }

    /**
     *  Motion locks to restrict linear and angular movement. Caution: may lead to softer
     * 	 constraints along the locked direction
     */
    public void setMotionLocks(b2MotionLocks toCopyFrom) {
        getBufPtr().copyFrom(CHandler.IS_64_BIT ? 72 : 60, toCopyFrom.getBufPtr(), 0, 3);
    }

    /**
     * Set this flag to false if this body should never fall asleep.
     */
    public boolean enableSleep() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 75 : 63);
    }

    /**
     * Set this flag to false if this body should never fall asleep.
     */
    public void enableSleep(boolean enableSleep) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 75 : 63, enableSleep);
    }

    /**
     * Is this body initially awake or sleeping?
     */
    public boolean isAwake() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 76 : 64);
    }

    /**
     * Is this body initially awake or sleeping?
     */
    public void isAwake(boolean isAwake) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 76 : 64, isAwake);
    }

    /**
     *  Treat this dynamic body as a high speed object that performs continuous collision detection
     * 	 against dynamic and kinematic bodies, but not other bullet bodies.
     * 	 @warning Bullets should be used sparingly. They are not a solution for general
     * 	 dynamic-versus-dynamic continuous collision. They do not guarantee accurate collision if
     * 	 both bodies are fast moving because the bullet does a continuous check after all non-bullet
     * 	 bodies have moved. You could get unlucky and have the bullet body end a time step very close
     * 	 to a non-bullet body and the non-bullet body then moves over the bullet body. In continuous
     * 	 collision, initial overlap is ignored to avoid freezing bodies in place. I do not recommend
     * 	 using them for game projectiles if precise collision timing is needed. Instead consider
     * 	 using a ray or shape cast. You can use a marching ray or shape cast for a projectile that
     * 	 moves over time. If you want a fast moving projectile to collide with a fast moving target,
     * 	 you need to consider the relative movement in your ray or shape cast. This is out of the
     * 	 scope of Box2D. So what are good use cases for bullets? Pinball games or games with dynamic
     * 	 containers that hold other objects. It should be a use case where it doesn't break the game
     * 	 if there is a collision missed, but having them captured improves the quality of the game.
     */
    public boolean isBullet() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 77 : 65);
    }

    /**
     *  Treat this dynamic body as a high speed object that performs continuous collision detection
     * 	 against dynamic and kinematic bodies, but not other bullet bodies.
     * 	 @warning Bullets should be used sparingly. They are not a solution for general
     * 	 dynamic-versus-dynamic continuous collision. They do not guarantee accurate collision if
     * 	 both bodies are fast moving because the bullet does a continuous check after all non-bullet
     * 	 bodies have moved. You could get unlucky and have the bullet body end a time step very close
     * 	 to a non-bullet body and the non-bullet body then moves over the bullet body. In continuous
     * 	 collision, initial overlap is ignored to avoid freezing bodies in place. I do not recommend
     * 	 using them for game projectiles if precise collision timing is needed. Instead consider
     * 	 using a ray or shape cast. You can use a marching ray or shape cast for a projectile that
     * 	 moves over time. If you want a fast moving projectile to collide with a fast moving target,
     * 	 you need to consider the relative movement in your ray or shape cast. This is out of the
     * 	 scope of Box2D. So what are good use cases for bullets? Pinball games or games with dynamic
     * 	 containers that hold other objects. It should be a use case where it doesn't break the game
     * 	 if there is a collision missed, but having them captured improves the quality of the game.
     */
    public void isBullet(boolean isBullet) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 77 : 65, isBullet);
    }

    /**
     * Used to disable a body. A disabled body does not move or collide.
     */
    public boolean isEnabled() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 78 : 66);
    }

    /**
     * Used to disable a body. A disabled body does not move or collide.
     */
    public void isEnabled(boolean isEnabled) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 78 : 66, isEnabled);
    }

    /**
     *  This allows this body to bypass rotational speed limits. Should only be used for circular
     * 	 objects, like wheels.
     */
    public boolean allowFastRotation() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 79 : 67);
    }

    /**
     *  This allows this body to bypass rotational speed limits. Should only be used for circular
     * 	 objects, like wheels.
     */
    public void allowFastRotation(boolean allowFastRotation) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 79 : 67, allowFastRotation);
    }

    /**
     *  Enable contact recycling. True by default. Leaving this enabled improves performance but may
     * 	 lead to ghost collisions that should be avoided on characters.
     */
    public boolean enableContactRecycling() {
        return getBufPtr().getBoolean(CHandler.IS_64_BIT ? 80 : 68);
    }

    /**
     *  Enable contact recycling. True by default. Leaving this enabled improves performance but may
     * 	 lead to ghost collisions that should be avoided on characters.
     */
    public void enableContactRecycling(boolean enableContactRecycling) {
        getBufPtr().setBoolean(CHandler.IS_64_BIT ? 80 : 68, enableContactRecycling);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public int internalValue() {
        return getBufPtr().getInt(CHandler.IS_64_BIT ? 84 : 72);
    }

    /**
     * Used internally to detect a valid definition. DO NOT SET.
     */
    public void internalValue(int internalValue) {
        getBufPtr().setInt(CHandler.IS_64_BIT ? 84 : 72, internalValue);
    }

    public static final class b2BodyDefPointer extends StackElementPointer<b2BodyDef> {

        public b2BodyDefPointer(VoidPointer pointer) {
            super(pointer);
        }

        public b2BodyDefPointer(long pointer, boolean freeOnGC) {
            super(pointer, freeOnGC);
        }

        public b2BodyDefPointer(long pointer, boolean freeOnGC, int capacity) {
            super(pointer, freeOnGC, capacity * __size);
        }

        public b2BodyDefPointer(long pointer, boolean freeOnGC, Pointing parent) {
            super(pointer, freeOnGC);
            setParent(parent);
        }

        public b2BodyDefPointer(long pointer, boolean freeOnGC, int capacity, Pointing parent) {
            super(pointer, freeOnGC, capacity * __size);
            setParent(parent);
        }

        public b2BodyDefPointer() {
            this(1, true);
        }

        public b2BodyDefPointer(int count, boolean freeOnGC) {
            super(__size, count, freeOnGC);
        }

        public int getSize() {
            return __size;
        }

        protected b2BodyDef createStackElement(long ptr, boolean freeOnGC) {
            return new b2BodyDef(ptr, freeOnGC);
        }
    }
}
