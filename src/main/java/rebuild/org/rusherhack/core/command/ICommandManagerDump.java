package rebuild.org.rusherhack.core.command;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/command/ICommandManager.class
public final class ICommandManagerDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/command/ICommandManager", "Ljava/lang/Object;Lorg/rusherhack/core/feature/IFeatureManager<Lorg/rusherhack/core/command/AbstractCommand;>;", "java/lang/Object", new String[] { "org/rusherhack/core/feature/IFeatureManager" });

classWriter.visitSource("ICommandManager.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getCommandProcessor", "()Lorg/rusherhack/core/command/processing/ICommandProcessor;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getPrefix", "()Ljava/lang/String;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getDispatcher", "()Lorg/rusherhack/core/command/dispatch/ICommandDispatcher;", "()Lorg/rusherhack/core/command/dispatch/ICommandDispatcher<*>;", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
