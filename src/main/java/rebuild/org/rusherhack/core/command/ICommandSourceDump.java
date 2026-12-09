package rebuild.org.rusherhack.core.command;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/command/ICommandSource.class
public final class ICommandSourceDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/command/ICommandSource", null, "java/lang/Object", null);

classWriter.visitSource("ICommandSource.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "validate", "(Lorg/rusherhack/core/command/CommandData;)Z", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
