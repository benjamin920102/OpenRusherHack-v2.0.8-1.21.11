package rebuild.org.rusherhack.core.command.dispatch;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/command/dispatch/ICommandDispatcher.class
public final class ICommandDispatcherDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/command/dispatch/ICommandDispatcher", "<T:Ljava/lang/Object;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("ICommandDispatcher.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "execute", "(Lorg/rusherhack/core/command/ICommandSource;Ljava/lang/String;)Ljava/lang/Object;", "(Lorg/rusherhack/core/command/ICommandSource;Ljava/lang/String;)TT;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "dispatch", "(Lorg/rusherhack/core/command/ICommandSource;Ljava/lang/String;)Ljava/lang/Object;", "(Lorg/rusherhack/core/command/ICommandSource;Ljava/lang/String;)TT;", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
