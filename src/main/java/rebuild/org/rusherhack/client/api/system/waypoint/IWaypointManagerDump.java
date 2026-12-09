package rebuild.org.rusherhack.client.api.system.waypoint;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/system/waypoint/IWaypointManager.class
public final class IWaypointManagerDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/system/waypoint/IWaypointManager", null, "java/lang/Object", null);

classWriter.visitSource("IWaypointManager.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "addWaypoint", "(Lorg/rusherhack/client/api/system/waypoint/Waypoint;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getWaypoints", "()Ljava/util/List;", "()Ljava/util/List<Lorg/rusherhack/client/api/system/waypoint/Waypoint;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getWaypointForCurrentServer", "(Ljava/lang/String;)Lorg/rusherhack/client/api/system/waypoint/Waypoint;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "removeWaypoint", "(Lorg/rusherhack/client/api/system/waypoint/Waypoint;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getWaypointsForServer", "(Ljava/lang/String;)Ljava/util/List;", "(Ljava/lang/String;)Ljava/util/List<Lorg/rusherhack/client/api/system/waypoint/Waypoint;>;", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
