package rebuild.org.rusherhack.core.command.processing;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/command/processing/ICommandProcessor.class
public final class ICommandProcessorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/command/processing/ICommandProcessor", null, "java/lang/Object", null);

classWriter.visitSource("ICommandProcessor.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "addArgumentParser", "(Ljava/lang/Class;Lorg/rusherhack/core/command/argument/parser/IArg;)V", "(Ljava/lang/Class<*>;Lorg/rusherhack/core/command/argument/parser/IArg<*>;)V", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getArgumentParser", "(Ljava/lang/Class;)Lorg/rusherhack/core/command/argument/parser/IArg;", "(Ljava/lang/Class<*>;)Lorg/rusherhack/core/command/argument/parser/IArg<*>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "addArgumentParser", "(Ljava/util/function/Predicate;Lorg/rusherhack/core/command/argument/parser/IArg;)V", "(Ljava/util/function/Predicate<Ljava/lang/Class<*>;>;Lorg/rusherhack/core/command/argument/parser/IArg<*>;)V", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
