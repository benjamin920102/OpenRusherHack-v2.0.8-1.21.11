package rebuild.com.github.weisj.jsvg.rh.nodes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/ShapeNode.class
public final class ShapeNodeDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "com/github/weisj/jsvg/rh/nodes/ShapeNode", null, "com/github/weisj/jsvg/rh/nodes/RenderableSVGNode", new String[] { "com/github/weisj/jsvg/rh/nodes/prototype/HasShape", "com/github/weisj/jsvg/rh/nodes/prototype/HasPaintContext", "com/github/weisj/jsvg/rh/nodes/prototype/HasFontContext", "com/github/weisj/jsvg/rh/nodes/prototype/HasVectorEffects", "com/github/weisj/jsvg/rh/nodes/prototype/Instantiator" });
classWriter.visitSource("ShapeNode.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "ElementRelation", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/ShapeNode$1", null, null, ACC_STATIC | ACC_SYNTHETIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/prototype/HasShape$Box", "com/github/weisj/jsvg/rh/nodes/prototype/HasShape", "Box", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "Accessor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "ShapePaintContext", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "PaintShape", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "ShapeMarkerInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "paintContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "fontSize", "Lcom/github/weisj/jsvg/rh/attributes/font/FontSize;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "fontSizeAdjust", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "pathLength", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "markerStart", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "markerMid", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "markerEnd", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "vectorEffects", "Ljava/util/Set;", "Ljava/util/Set<Lcom/github/weisj/jsvg/rh/attributes/VectorEffect;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/RenderableSVGNode", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "paintContext", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, null);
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
methodVisitor.visitLineNumber(69, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "paintContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fontSpec", "()Lcom/github/weisj/jsvg/rh/nodes/prototype/Mutator;", "()Lcom/github/weisj/jsvg/rh/nodes/prototype/Mutator<Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;>;", null);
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
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("mutate", "(Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;)Lcom/github/weisj/jsvg/rh/nodes/prototype/Mutator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "lambda$fontSpec$0", "(Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;)Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;", false), Type.getType("(Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;)Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "shape", "()Lcom/github/weisj/jsvg/rh/geometry/SVGShape;", null, null);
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
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "vectorEffects", "()Ljava/util/Set;", "()Ljava/util/Set<Lcom/github/weisj/jsvg/rh/attributes/VectorEffect;>;", null);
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
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "vectorEffects", "Ljava/util/Set;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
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
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/RenderableSVGNode", "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(89, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "parse", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "paintContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(91, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontParser", "parseFontSize", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/attributes/font/FontSize;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "fontSize", "Lcom/github/weisj/jsvg/rh/attributes/font/FontSize;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(92, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontParser", "parseSizeAdjust", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "fontSizeAdjust", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(94, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "buildShape", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/geometry/SVGShape;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(95, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("pathLength");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "NONE", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "UNSPECIFIED", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "pathLength", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(100, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("marker");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getValue", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation", "TEMPLATE", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getElementByHref", "(Ljava/lang/Class;Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/Marker");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(102, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("marker-start");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getValue", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation", "TEMPLATE", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getElementByHref", "(Ljava/lang/Class;Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/Marker");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerStart", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(104, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerStart", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerStart", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(106, label9);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Marker"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("marker-mid");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getValue", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation", "TEMPLATE", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getElementByHref", "(Ljava/lang/Class;Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/Marker");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerMid", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(108, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerMid", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerMid", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(110, label11);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("marker-end");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getValue", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation", "TEMPLATE", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getElementByHref", "(Ljava/lang/Class;Ljava/lang/String;Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode$ElementRelation;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/Marker");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerEnd", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(112, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerEnd", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerEnd", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(114, label13);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/VectorEffect", "parse", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Ljava/util/Set;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "vectorEffects", "Ljava/util/Set;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(115, label14);
methodVisitor.visitInsn(RETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label15, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label15, 1);
methodVisitor.visitLocalVariable("template", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label7, label15, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "buildShape", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/geometry/SVGShape;", null, null);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "untransformedElementShape", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/prototype/HasShape$Box;)Ljava/awt/Shape;", null, null);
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
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(121, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/geometry/SVGShape", "shape", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/awt/Shape;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(122, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/ShapeNode$1", "$SwitchMap$com$github$weisj$jsvg$nodes$prototype$HasShape$Box", "[I");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/prototype/HasShape$Box", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
methodVisitor.visitLookupSwitchInsn(label4, new int[] { 1, 2 }, new Label[] { label2, label3 });
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(124, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/awt/Shape"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(126, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Area");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Area", "<init>", "(Ljava/awt/Shape;)V", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(127, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Area");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "computeEffectiveStroke", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/awt/Stroke;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/Stroke", "createStrokedShape", "(Ljava/awt/Shape;)Ljava/awt/Shape;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Area", "<init>", "(Ljava/awt/Shape;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Area", "add", "(Ljava/awt/geom/Area;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(128, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(130, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalStateException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Unexpected value: ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalStateException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("area", "Ljava/awt/geom/Area;", null, label5, label4, 4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("box", "Lcom/github/weisj/jsvg/rh/nodes/prototype/HasShape$Box;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("realShape", "Ljava/awt/Shape;", null, label1, label7, 3);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "untransformedElementBounds", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/prototype/HasShape$Box;)Ljava/awt/geom/Rectangle2D;", null, null);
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
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/geometry/SVGShape", "bounds", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Z)Ljava/awt/geom/Rectangle2D;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/ShapeNode$1", "$SwitchMap$com$github$weisj$jsvg$nodes$prototype$HasShape$Box", "[I");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/prototype/HasShape$Box", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
methodVisitor.visitLookupSwitchInsn(label4, new int[] { 1, 2 }, new Label[] { label2, label3 });
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(139, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/awt/geom/Rectangle2D"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(141, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "strokeContext", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", true);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(142, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(143, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", true);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(144, label8);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCMPL);
methodVisitor.visitJumpInsn(IFLE, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "grow", "(Ljava/awt/geom/Rectangle2D;D)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(146, label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/attributes/value/LengthValue"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(149, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalStateException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Unexpected value: ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalStateException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("stroke", "F", null, label8, label6, 5);
methodVisitor.visitLocalVariable("strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", null, label5, label4, 4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("box", "Lcom/github/weisj/jsvg/rh/nodes/prototype/HasShape$Box;", null, label0, label9, 2);
methodVisitor.visitLocalVariable("bounds", "Ljava/awt/geom/Rectangle2D;", null, label1, label9, 3);
methodVisitor.visitMaxs(4, 6);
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
methodVisitor.visitLineNumber(155, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/nodes/Marker");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("node", "Lcom/github/weisj/jsvg/rh/nodes/SVGNode;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "computeEffectiveStroke", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/awt/Stroke;", null, null);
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
methodVisitor.visitLineNumber(159, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(160, label1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitVarInsn(FSTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(161, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "pathLength", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "isSpecified", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(162, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "pathLength", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(DSTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(163, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/geometry/SVGShape", "pathLength", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)D", true);
methodVisitor.visitVarInsn(DSTORE, 6);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(164, label6);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(FSTORE, 3);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(166, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/renderer/MeasureContext", Opcodes.FLOAT}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "stroke", "(F)Ljava/awt/Stroke;", false);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("effectiveLength", "D", null, label5, label3, 4);
methodVisitor.visitLocalVariable("actualLength", "D", null, label6, label3, 6);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("measureContext", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label1, label7, 2);
methodVisitor.visitLocalVariable("pathLengthFactor", "F", null, label2, label7, 3);
methodVisitor.visitMaxs(4, 8);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "render", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(171, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/geometry/SVGShape", "shape", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/awt/Shape;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(172, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/geometry/SVGShape", "usesOptimizedBoundsCalculation", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(173, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/geometry/SVGShape", "bounds", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Z)Ljava/awt/geom/Rectangle2D;", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(174, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/awt/Shape"}, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/awt/geom/Rectangle2D"});
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(176, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "computeEffectiveStroke", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/awt/Stroke;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(177, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shape", "Lcom/github/weisj/jsvg/rh/geometry/SVGShape;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/geometry/SVGShape", "canBeFilled", "()Z", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(178, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "paintOrder", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;", true);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(179, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "vectorEffects", "()Ljava/util/Set;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(180, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "transform", "()Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "toAwtTransform", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/attributes/value/TransformValue;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "<init>", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/util/Set;Ljava/awt/Stroke;Ljava/awt/geom/AffineTransform;)V", false);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "<init>", "(Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerStart", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerMid", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "markerEnd", "Lcom/github/weisj/jsvg/rh/nodes/Marker;");
methodVisitor.visitVarInsn(ALOAD, 0);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(183, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "shouldPaintStartEndMarkersInMiddle", "()Z", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;Lcom/github/weisj/jsvg/rh/nodes/Marker;Lcom/github/weisj/jsvg/rh/nodes/Marker;Lcom/github/weisj/jsvg/rh/nodes/Marker;Z)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(177, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "renderWithPaintOrder", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;ZLcom/github/weisj/jsvg/rh/attributes/PaintOrder;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(184, label12);
methodVisitor.visitInsn(RETURN);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label13, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label13, 1);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label13, 2);
methodVisitor.visitLocalVariable("paintShape", "Ljava/awt/Shape;", null, label1, label13, 3);
methodVisitor.visitLocalVariable("bounds", "Ljava/awt/geom/Rectangle2D;", null, label5, label13, 4);
methodVisitor.visitLocalVariable("effectiveStroke", "Ljava/awt/Stroke;", null, label6, label13, 5);
{
annotationVisitor0 = methodVisitor.visitLocalVariableAnnotation(1073741824, null, new Label[] { label5 }, new Label[] { label13 }, new int[] { 4 }, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitMaxs(12, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "shouldPaintStartEndMarkersInMiddle", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(187, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "paintContext", "()Lcom/github/weisj/jsvg/rh/nodes/prototype/Mutator;", null, null);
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
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "paintContext", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$fontSpec$0", "(Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;)Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "fontSize", "Lcom/github/weisj/jsvg/rh/attributes/font/FontSize;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/ShapeNode", "fontSizeAdjust", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec", "withFontSize", "(Lcom/github/weisj/jsvg/rh/attributes/font/FontSize;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("s", "Lcom/github/weisj/jsvg/rh/attributes/font/MeasurableFontSpec;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
