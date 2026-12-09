package rebuild.org.rusherhack.core.notification;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/notification/INotifiable.class
public final class INotifiableDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/notification/INotifiable", null, "java/lang/Object", null);

classWriter.visitSource("INotifiable.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "sendNotification", "(Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "sendNotification", "(Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
