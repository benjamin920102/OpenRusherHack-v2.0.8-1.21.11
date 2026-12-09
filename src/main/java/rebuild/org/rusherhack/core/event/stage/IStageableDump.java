package rebuild.org.rusherhack.core.event.stage;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/event/stage/IStageable.class
public final class IStageableDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V16, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/event/stage/IStageable", null, "java/lang/Object", null);

classWriter.visitSource("IStageable.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getStage", "()Lorg/rusherhack/core/event/stage/Stage;", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
