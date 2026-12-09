package rebuild.com.github.weisj.jsvg.rh.ui;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/ui/AnimationPlayer$FrameAction.class
public final class AnimationPlayer$FrameActionDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "com/github/weisj/jsvg/rh/ui/AnimationPlayer$FrameAction", null, "java/lang/Object", null);

classWriter.visitSource("AnimationPlayer.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/ui/AnimationPlayer$FrameAction", "com/github/weisj/jsvg/rh/ui/AnimationPlayer", "FrameAction", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "runFrame", "(J)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
