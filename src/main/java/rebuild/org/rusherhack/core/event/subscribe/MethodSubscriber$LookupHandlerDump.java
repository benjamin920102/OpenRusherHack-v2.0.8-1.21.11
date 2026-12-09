package rebuild.org.rusherhack.core.event.subscribe;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/event/subscribe/MethodSubscriber$LookupHandler.class
public final class MethodSubscriber$LookupHandlerDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V16, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "org/rusherhack/core/event/subscribe/MethodSubscriber$LookupHandler", null, "java/lang/Object", null);

classWriter.visitSource("MethodSubscriber.java", null);

classWriter.visitNestHost("org/rusherhack/core/event/subscribe/MethodSubscriber");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "lookup", "(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;", "(Ljava/lang/Class<*>;)Ljava/lang/invoke/MethodHandles$Lookup;", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
