package rebuild.org.rusherhack.core.event;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/event/IEventBus.class
public final class IEventBusDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V16, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/event/IEventBus", null, "java/lang/Object", null);

classWriter.visitSource("IEventBus.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "post", "(Lorg/rusherhack/core/event/type/Event;Ljava/lang/Runnable;Lorg/rusherhack/core/event/stage/Stage;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "unsubscribe", "(Ljava/lang/Object;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "post", "(Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "subscribe", "(Ljava/lang/Object;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "post", "(Lorg/rusherhack/core/event/type/Event;Ljava/lang/Runnable;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "post", "(Lorg/rusherhack/core/event/type/Event;)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
