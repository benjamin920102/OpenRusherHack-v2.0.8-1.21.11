package rebuild.org.rusherhack.core.logging;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/logging/ILoggable.class
public final class ILoggableDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/logging/ILoggable", null, "java/lang/Object", null);

classWriter.visitSource("ILoggable.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getLogger", "()Lorg/rusherhack/core/logging/ILogger;", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
