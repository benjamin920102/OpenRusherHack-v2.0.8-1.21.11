package rebuild.com.github.weisj.jsvg.rh.nodes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/Pattern.class
public final class PatternDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
new Part3(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/Pattern", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseInnerViewContainer;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/nodes/prototype/ShapedContainer<Lcom/github/weisj/jsvg/rh/nodes/SVGNode;>;Lcom/github/weisj/jsvg/rh/nodes/prototype/Instantiator;", "com/github/weisj/jsvg/rh/nodes/container/BaseInnerViewContainer", new String[] { "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/nodes/prototype/ShapedContainer", "com/github/weisj/jsvg/rh/nodes/prototype/Instantiator" });
classWriter.visitSource("Pattern.java", null);
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/ElementCategories;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Container");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/PermittedContent;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("categories");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Animation");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Descriptive");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Shape");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Structural");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Gradient");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("anyOf");
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Anchor;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/ClipPath;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Image;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Mask;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Pattern;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Style;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/text/Text;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/View;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("java/awt/geom/Point2D$Float", "java/awt/geom/Point2D", "Float", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "ElementRelation", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("java/awt/geom/Rectangle2D$Double", "java/awt/geom/Rectangle2D", "Double", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier", "com/github/weisj/jsvg/rh/util/BlittableImage", "BufferSurfaceSupplier", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAG", "Ljava/lang/String;", null, "pattern");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "patternContentUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "patternTransform", "Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/BaseInnerViewContainer", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tagName", "()Ljava/lang/String;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitLdcInsn("pattern");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "outerLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Point2D$Float");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Point2D$Float", "<init>", "(FF)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "anchorLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(90, label0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "defaultOverflow", "()Lcom/github/weisj/jsvg/rh/attributes/Overflow;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(95, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Overflow", "Hidden", "Lcom/github/weisj/jsvg/rh/attributes/Overflow;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "size", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/view/FloatSize;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(100, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/view/FloatSize");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(101, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(102, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/view/FloatSize", "<init>", "(FF)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(100, label3);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label4, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/BaseInnerViewContainer", "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(108, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/Pattern", "parseTemplate", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/nodes/Pattern;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(110, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(111, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "preserveAspectRatio", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "preserveAspectRatio", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio;");
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 2, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio"});
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "preserveAspectRatio", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(113, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("patternUnits");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(114, label7);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label8);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String"});
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/UnitType", "ObjectBoundingBox", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(113, label9);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 4, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/UnitType"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/UnitType");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(115, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("patternContentUnits");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(116, label11);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label12 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label12);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternContentUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label13 = new Label();
methodVisitor.visitJumpInsn(GOTO, label13);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String"});
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/UnitType", "UserSpaceOnUse", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(115, label13);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 4, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/UnitType"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/UnitType");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternContentUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(118, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("x");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(119, label15);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label16 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label16);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label17 = new Label();
methodVisitor.visitJumpInsn(GOTO, label17);
methodVisitor.visitLabel(label16);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 4, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension"});
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitLabel(label17);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 5, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "com/github/weisj/jsvg/rh/geometry/size/Length"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(120, label18);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(121, label19);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("y");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(122, label20);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label21 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label21);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label22 = new Label();
methodVisitor.visitJumpInsn(GOTO, label22);
methodVisitor.visitLabel(label21);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 4, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension"});
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitLabel(label22);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 5, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "com/github/weisj/jsvg/rh/geometry/size/Length"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(123, label23);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(125, label24);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("width");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(126, label25);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label26 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label26);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label27 = new Label();
methodVisitor.visitJumpInsn(GOTO, label27);
methodVisitor.visitLabel(label26);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 4, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension"});
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitLabel(label27);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 5, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "com/github/weisj/jsvg/rh/geometry/size/Length"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(127, label28);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coerceNonNegative", "()Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(128, label29);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(129, label30);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("height");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(130, label31);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label32 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label32);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label33 = new Label();
methodVisitor.visitJumpInsn(GOTO, label33);
methodVisitor.visitLabel(label32);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 4, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension"});
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitLabel(label33);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "com/github/weisj/jsvg/rh/nodes/Pattern"}, 5, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/lang/String", "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "com/github/weisj/jsvg/rh/geometry/size/Length"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(131, label34);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coerceNonNegative", "()Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(132, label35);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(134, label36);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("patternTransform");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "parseTransform", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternTransform", "Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;");
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(135, label37);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternTransform", "Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;");
Label label38 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label38);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitJumpInsn(IFNULL, label38);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternTransform", "Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternTransform", "Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;");
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(136, label38);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label39, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label39, 1);
methodVisitor.visitLocalVariable("template", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label2, label39, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}
}
private static final class Part2 implements Opcodes {
final ClassWriter classWriter;
Part2(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "parseTemplate", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(139, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Pattern;"));
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(140, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getHref", "()Ljava/lang/String;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation", "TEMPLATE", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getElementByHref", "(Ljava/lang/Class;Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/Pattern");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(141, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern"}, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Pattern"});
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("template", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label2, label5, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(146, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "isZero", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "isZero", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/paint/SVGPaint", "isVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", true);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fillShape", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(152, label0);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/Shape", "getBounds2D", "()Ljava/awt/geom/Rectangle2D;", true);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/awt/geom/Rectangle2D"});
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(155, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInvokeDynamicInsn("get", "(Lcom/github/weisj/jsvg/rh/nodes/Pattern;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/Pattern", "lambda$fillShape$0", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/awt/Paint;", false), Type.getType("()Ljava/awt/Paint;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "setPaint", "(Ljava/util/function/Supplier;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(156, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "fillShape", "(Ljava/awt/Shape;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(157, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("shape", "Ljava/awt/Shape;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("bounds", "Ljava/awt/geom/Rectangle2D;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("b", "Ljava/awt/geom/Rectangle2D;", null, label3, label6, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "drawShape", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(162, label0);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/Shape", "getBounds2D", "()Ljava/awt/geom/Rectangle2D;", true);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/awt/geom/Rectangle2D"});
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(163, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInvokeDynamicInsn("get", "(Lcom/github/weisj/jsvg/rh/nodes/Pattern;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/Pattern", "lambda$drawShape$1", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/awt/Paint;", false), Type.getType("()Ljava/awt/Paint;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "setPaint", "(Ljava/util/function/Supplier;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(164, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "drawShape", "(Ljava/awt/Shape;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(165, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("shape", "Ljava/awt/Shape;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("bounds", "Ljava/awt/geom/Rectangle2D;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("b", "Ljava/awt/geom/Rectangle2D;", null, label3, label6, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
}
}
private static final class Part3 implements Opcodes {
final ClassWriter classWriter;
Part3(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "paintForBounds", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/awt/Paint;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(169, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(170, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/UnitType", "computeViewBounds", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Ljava/awt/geom/Rectangle2D$Double;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(173, label2);
methodVisitor.visitInvokeDynamicInsn("createBufferSurface", "()Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ImageUtil", "createCompatibleTransparentImage", "(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;", false), Type.getType("(Ljava/awt/geom/AffineTransform;DD)Ljava/awt/image/BufferedImage;")});
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternContentUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/BlittableImage", "create", "(Lcom/github/weisj/jsvg/rh/util/BlittableImage$BufferSurfaceSupplier;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/attributes/UnitType;)Lcom/github/weisj/jsvg/rh/util/BlittableImage;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(177, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/PaintParser", "DEFAULT_COLOR", "Ljava/awt/Color;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(179, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"com/github/weisj/jsvg/rh/renderer/MeasureContext", "java/awt/geom/Rectangle2D$Double", "com/github/weisj/jsvg/rh/util/BlittableImage"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lcom/github/weisj/jsvg/rh/nodes/Pattern;Ljava/awt/geom/Rectangle2D$Double;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/Pattern", "lambda$paintForBounds$2", "(Ljava/awt/geom/Rectangle2D$Double;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", false), Type.getType("(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/util/BlittableImage", "render", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Ljava/util/function/BiConsumer;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(187, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternTransform", "Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(188, label7);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/paint/impl/TransformedPaint");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/awt/TexturePaint");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/util/BlittableImage", "image", "()Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/TexturePaint", "<init>", "(Ljava/awt/image/BufferedImage;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternTransform", "Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;");
methodVisitor.visitVarInsn(ALOAD, 4);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(189, label8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/value/TransformValue", "get", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/paint/impl/TransformedPaint", "<init>", "(Ljava/awt/Paint;Ljava/awt/geom/AffineTransform;)V", false);
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(190, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/awt/TexturePaint");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/util/BlittableImage", "image", "()Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/TexturePaint", "<init>", "(Ljava/awt/image/BufferedImage;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(187, label9);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/awt/Paint"});
methodVisitor.visitInsn(ARETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label10, 2);
methodVisitor.visitLocalVariable("bounds", "Ljava/awt/geom/Rectangle2D;", null, label0, label10, 3);
methodVisitor.visitLocalVariable("measure", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label1, label10, 4);
methodVisitor.visitLocalVariable("patternBounds", "Ljava/awt/geom/Rectangle2D$Double;", null, label2, label10, 5);
methodVisitor.visitLocalVariable("blittableImage", "Lcom/github/weisj/jsvg/rh/util/BlittableImage;", null, label3, label10, 6);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "requiresInstantiation", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(195, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canInstantiate", "(Lcom/github/weisj/jsvg/rh/nodes/SVGNode;)Z", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(200, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("node", "Lcom/github/weisj/jsvg/rh/nodes/SVGNode;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$paintForBounds$2", "(Ljava/awt/geom/Rectangle2D$Double;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(180, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "patternContentUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/UnitType", "UserSpaceOnUse", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(181, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D$Double", "getX", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D$Double", "getY", "()D", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "translate", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;DD)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(183, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/view/FloatSize");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/view/FloatSize", "<init>", "(Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Pattern", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/Pattern", "renderWithSize", "(Lcom/github/weisj/jsvg/rh/view/FloatSize;Lcom/github/weisj/jsvg/rh/view/ViewBox;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(184, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("patternBounds", "Ljava/awt/geom/Rectangle2D$Double;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("out", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("ctx", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label4, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$drawShape$1", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/awt/Paint;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(163, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/Pattern", "paintForBounds", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/awt/Paint;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("b", "Ljava/awt/geom/Rectangle2D;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$fillShape$0", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/awt/Paint;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(155, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/Pattern", "paintForBounds", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/Rectangle2D;)Ljava/awt/Paint;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Pattern;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("b", "Ljava/awt/geom/Rectangle2D;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
